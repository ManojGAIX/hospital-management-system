package com.hospital.mapper;

import com.hospital.dto.AppointmentDTO;
import com.hospital.model.Appointment;
import com.hospital.model.Patient;

public class AppointmentMapper {

    public static Appointment toEntity(AppointmentDTO dto, Patient patient) {
        Appointment a = new Appointment();
        a.setId(dto.getId());
        a.setDate(dto.getDate());
        a.setDoctorName(dto.getDoctorName());
        a.setStatus(dto.getStatus());
        a.setPatient(patient);
        a.setVisitType(dto.getVisitType());
        a.setQueueNumber(dto.getQueueNumber());
        a.setPaymentMode(dto.getPaymentMode());
        a.setRegistrationFee(dto.getRegistrationFee());
        a.setConsultationFee(dto.getConsultationFee());
        a.setIdempotencyKey(dto.getIdempotencyKey());
        return a;
    }

    public static AppointmentDTO toDTO(Appointment a) {
        AppointmentDTO dto = new AppointmentDTO();

        dto.setId(a.getId());
        dto.setDate(a.getDate());
        dto.setDoctorName(a.getDoctorName());
        dto.setStatus(a.getStatus());

        dto.setPatientId(a.getPatient().getId());

        dto.setPatientName(a.getPatient().getName());

        dto.setVisitNumber(a.getVisitNumber());
        dto.setVisitType(a.getVisitType());
        dto.setQueueNumber(a.getQueueNumber());
        
        dto.setPaymentMode(a.getPaymentMode());
        dto.setRegistrationFee(a.getRegistrationFee());
        dto.setConsultationFee(a.getConsultationFee());
        dto.setIdempotencyKey(a.getIdempotencyKey());

        return dto;
    }
}