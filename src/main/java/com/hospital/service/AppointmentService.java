package com.hospital.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.AppointmentDTO;
import com.hospital.dto.AppointmentReceiptDTO;
import com.hospital.exceptionHandler.ResourceNotFoundException;
import com.hospital.mapper.AppointmentMapper;
import com.hospital.model.Appointment;
import com.hospital.model.AppointmentPayment;
import com.hospital.model.Patient;
import com.hospital.model.PatientVisit;
import com.hospital.model.SystemConfig;
import com.hospital.repository.AppointmentPaymentRepository;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.PatientRepository;
import com.hospital.repository.PatientVisitRepository;
import com.hospital.repository.SystemConfigRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    @Autowired
    private PatientRepository patientRepo;
    
    @Autowired private PatientVisitRepository patientVisitRepo;
    @Autowired private PatientVisitService visitService;
    
    @Autowired
    private AppointmentPaymentRepository appointmentPaymentRepo;

    @Autowired
    private SystemConfigRepository configRepo;

    @Transactional
    public AppointmentDTO save(AppointmentDTO dto) {
        if (dto.getIdempotencyKey() != null && !dto.getIdempotencyKey().trim().isEmpty()) {
            Optional<Appointment> existing = repo.findByIdempotencyKey(dto.getIdempotencyKey().trim());
            if (existing.isPresent()) {
                return AppointmentMapper.toDTO(existing.get());
            }
        } else if (dto.getPatientId() != null && dto.getDoctorName() != null && dto.getDate() != null) {
            Optional<Appointment> recent = repo.findFirstByPatientIdAndDoctorNameAndDateOrderByIdDesc(
                    dto.getPatientId(), dto.getDoctorName(), dto.getDate());
            if (recent.isPresent()) {
                Appointment app = recent.get();
                if (app.getCreatedDate() != null && app.getCreatedDate().isAfter(LocalDateTime.now().minusSeconds(10))) {
                    return AppointmentMapper.toDTO(app);
                }
            }
        }

        Patient patient = patientRepo.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Appointment a = AppointmentMapper.toEntity(dto, patient);
        
        patientVisitRepo.closeActiveVisits(dto.getPatientId());

        // Create Visit
        PatientVisit visit = new PatientVisit();
        
        visit.setPatientId(dto.getPatientId());
        visit.setVisitNumber(
                visitService.generateVisitNumber(dto.getPatientId()));
        visit.setVisitDate(LocalDate.now());
        visit.setVisitType(dto.getVisitType() != null ? dto.getVisitType() : "New Patient");	
        visit.setDoctorName(dto.getDoctorName());
        visit.setPatientName(patient.getName());
        visit.setStatus("ACTIVE");
        visit.setMobile(patient.getPhone());
        a.setVisitNumber(visit.getVisitNumber());

        patientVisitRepo.save(visit);

        // Compute Queue Number: count appointments for same doctor and same day
        String datePart = dto.getDate().substring(0, Math.min(dto.getDate().length(), 10)); // e.g. "2026-07-03"
        long queueNo = repo.findAll().stream()
            .filter(app -> app.getDoctorName() != null && app.getDoctorName().equalsIgnoreCase(dto.getDoctorName()) &&
                           app.getDate() != null && app.getDate().startsWith(datePart))
            .count() + 1;
        a.setQueueNumber((int) queueNo);
        a.setVisitType(dto.getVisitType() != null ? dto.getVisitType() : "New Patient");

        double registrationFee = 0;
        double consultationFee = 0;

        String visitType = dto.getVisitType() != null ? dto.getVisitType() : "New Patient";
        boolean isPreFollowUp = "PRE Follow-up".equalsIgnoreCase(visitType);
        boolean isFollowUp = "Follow-up".equalsIgnoreCase(visitType);

        if (!isPreFollowUp && !isFollowUp) {
            List<SystemConfig> opdCharges =
                    configRepo.findByCategory("OPD");

            for (SystemConfig config : opdCharges) {
                double amount =
                        Double.parseDouble(config.getConfigValue());
                if ("REGISTRATION_FEE".equalsIgnoreCase(config.getConfigKey())) {
                    registrationFee = amount;
                }
                if ("CONSULTATION_FEE".equalsIgnoreCase(config.getConfigKey())) {
                    consultationFee = amount;
                }
            }
        } else if (isFollowUp) {
            Optional<PatientVisit> latestVisitOpt =
                    patientVisitRepo.findTopByPatientIdOrderByIdDesc(dto.getPatientId());

            if (latestVisitOpt.isPresent()) {
                PatientVisit latestVisit = latestVisitOpt.get();
                LocalDate lastVisitDate = latestVisit.getVisitDate();
                LocalDate currentVisitDate = LocalDate.parse(dto.getDate().substring(0, 10));

                if (lastVisitDate != null && currentVisitDate != null) {
                    long daysDifference = ChronoUnit.DAYS.between(lastVisitDate, currentVisitDate);
                    if (daysDifference >= 0 && daysDifference <= 15) {
                        consultationFee = 100;
                    }
                }
            }
        }

        a.setRegistrationFee(registrationFee);
        a.setConsultationFee(consultationFee);
        a.setPaymentMode(dto.getPaymentMode() != null ? dto.getPaymentMode() : "CASH");

        // Save Appointment
        Appointment savedAppointment = repo.save(a);

        if (!isPreFollowUp && !isFollowUp) {
            List<SystemConfig> opdCharges =
                    configRepo.findByCategory("OPD");

            for (SystemConfig config : opdCharges) {
                double amount =
                        Double.parseDouble(config.getConfigValue());

                AppointmentPayment payment =
                        new AppointmentPayment();

                payment.setAppointmentId(savedAppointment.getId());
                payment.setPatientId(dto.getPatientId());
                payment.setChargeName(config.getConfigKey());
                payment.setAmount(amount);
                if (dto.getPaymentMode() != null && "PAY_LATER".equalsIgnoreCase(dto.getPaymentMode())) {
                    payment.setPaymentStatus("UNPAID");
                    payment.setPaymentDate(null);
                } else {
                    payment.setPaymentStatus("PAID");
                    payment.setPaymentDate(LocalDateTime.now());
                }
                if (dto.getPaymentMode() != null) {
                    try {
                        payment.setPaymentMode(com.hospital.enums.PaymentMode.valueOf(dto.getPaymentMode().toUpperCase()));
                    } catch (Exception e) {
                        payment.setPaymentMode(com.hospital.enums.PaymentMode.CASH);
                    }
                } else {
                    payment.setPaymentMode(com.hospital.enums.PaymentMode.CASH);
                }

                appointmentPaymentRepo.save(payment);
            }
        } else if (isFollowUp) {
            AppointmentPayment payment = new AppointmentPayment();
            payment.setAppointmentId(savedAppointment.getId());
            payment.setPatientId(dto.getPatientId());
            payment.setChargeName("CONSULTATION_FEE");
            payment.setAmount(consultationFee);
            payment.setPaymentStatus("PAID");
            payment.setPaymentDate(LocalDateTime.now());
            if (dto.getPaymentMode() != null) {
                try {
                    payment.setPaymentMode(com.hospital.enums.PaymentMode.valueOf(dto.getPaymentMode().toUpperCase()));
                } catch (Exception e) {
                    payment.setPaymentMode(com.hospital.enums.PaymentMode.CASH);
                }
            } else {
                payment.setPaymentMode(com.hospital.enums.PaymentMode.CASH);
            }
            appointmentPaymentRepo.save(payment);
        }

        AppointmentDTO response =
                AppointmentMapper.toDTO(savedAppointment);

        response.setPatientName(patient.getName());
        response.setVisitNumber(visit.getVisitNumber());

        response.setRegistrationFee(registrationFee);
        response.setConsultationFee(consultationFee);

        response.setPaymentDate(LocalDateTime.now());

        return response;
    }

   
    public List<AppointmentDTO> getAll() {
        return repo.findAll().stream()
                .map(AppointmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AppointmentDTO getById(Long id) {
        Appointment a = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        return AppointmentMapper.toDTO(a);
    }

    public AppointmentDTO update(Long id, AppointmentDTO dto) {
        Appointment existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        // Detect if doctor or date changed
        boolean doctorOrDateChanged = existing.getDoctorName() == null || existing.getDate() == null ||
                !existing.getDoctorName().equalsIgnoreCase(dto.getDoctorName()) ||
                !existing.getDate().substring(0, Math.min(existing.getDate().length(), 10))
                        .equals(dto.getDate().substring(0, Math.min(dto.getDate().length(), 10)));

        existing.setDate(dto.getDate());
        existing.setDoctorName(dto.getDoctorName());
        existing.setStatus(dto.getStatus());
        existing.setVisitType(dto.getVisitType() != null ? dto.getVisitType() : "New Patient");

        if (doctorOrDateChanged) {
            String datePart = dto.getDate().substring(0, Math.min(dto.getDate().length(), 10));
            long queueNo = repo.findAll().stream()
                .filter(app -> app.getDoctorName() != null && app.getDoctorName().equalsIgnoreCase(dto.getDoctorName()) &&
                               app.getDate() != null && app.getDate().startsWith(datePart) &&
                               !app.getId().equals(id))
                .count() + 1;
            existing.setQueueNumber((int) queueNo);
        }

        return AppointmentMapper.toDTO(repo.save(existing));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    public AppointmentReceiptDTO getReceipt(
            Long appointmentId) {

        Appointment appointment =
                repo.findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found"));

        List<AppointmentPayment> payments =
                appointmentPaymentRepo
                        .findByAppointmentId(
                                appointmentId);

        double registrationFee = 0;
        double consultationFee = 0;

        LocalDateTime paymentDate = null;

        for (AppointmentPayment payment : payments) {

            if ("REGISTRATION_FEE".equalsIgnoreCase(
                    payment.getChargeName())) {

                registrationFee =
                        payment.getAmount();
            }

            if ("CONSULTATION_FEE".equalsIgnoreCase(
                    payment.getChargeName())) {

                consultationFee =
                        payment.getAmount();
            }

            paymentDate =
                    payment.getPaymentDate();
        }

        AppointmentReceiptDTO dto =
                new AppointmentReceiptDTO();

        dto.setAppointmentId(
                appointment.getId());

        dto.setPatientId(
                appointment.getPatient().getId());

        dto.setPatientName(
                appointment.getPatient().getName());

        dto.setDoctorName(
                appointment.getDoctorName());

        dto.setVisitNumber(
                appointment.getVisitNumber());

        dto.setRegistrationFee(
                registrationFee);

        dto.setConsultationFee(
                consultationFee);

        dto.setPaymentDate(
                paymentDate);

        dto.setVisitType(
                appointment.getVisitType());

        dto.setQueueNumber(
                appointment.getQueueNumber());

        return dto;
    }
}