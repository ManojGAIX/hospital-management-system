package com.hospital.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.dto.PatientDTO;
import com.hospital.exceptionHandler.DuplicateResourceException;
import com.hospital.exceptionHandler.ResourceNotFoundException;
import com.hospital.mapper.PatientMapper;
import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;
import com.hospital.util.PatientCodeGenerator;

@Service
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // ==========================================
    // REGISTER PATIENT
    // ==========================================

    public PatientDTO save(PatientDTO dto) {

        validateDuplicatePhone(dto.getPhone(), null);

        Patient patient = PatientMapper.toEntity(dto);

        patient.setPatientCode(null);

        patient.setActive(true);

        Patient savedPatient = patientRepository.save(patient);

        savedPatient.setPatientCode(
                PatientCodeGenerator.generate(savedPatient.getId())
        );

        savedPatient = patientRepository.save(savedPatient);

        return PatientMapper.toDTO(savedPatient);
    }

    // ==========================================
    // GET ALL ACTIVE PATIENTS
    // ==========================================

    public List<PatientDTO> getAll() {

        return patientRepository.findByActiveTrue()
                .stream()
                .map(PatientMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    // ==========================================
    // GET PATIENT BY ID
    // ==========================================

    public PatientDTO getById(Long id) {

        Patient patient = patientRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with ID : " + id));

        return PatientMapper.toDTO(patient);
    }

    // ==========================================
    // UPDATE PATIENT
    // ==========================================

    public PatientDTO update(Long id, PatientDTO dto) {

        Patient existingPatient = patientRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with ID : " + id));

        validateDuplicatePhone(dto.getPhone(), id);

        existingPatient.setName(dto.getName());
        existingPatient.setAge(dto.getAge());
        existingPatient.setDateOfBirth(dto.getDateOfBirth());
        existingPatient.setGender(dto.getGender());

        existingPatient.setBloodGroup(dto.getBloodGroup());
        existingPatient.setMaritalStatus(dto.getMaritalStatus());
        existingPatient.setOccupation(dto.getOccupation());
        existingPatient.setNationality(dto.getNationality());

        existingPatient.setPhone(dto.getPhone());
        existingPatient.setEmail(dto.getEmail());

        existingPatient.setAddress(dto.getAddress());
        existingPatient.setCity(dto.getCity());
        existingPatient.setState(dto.getState());
        existingPatient.setPincode(dto.getPincode());

        existingPatient.setEmergencyContactName(dto.getEmergencyContactName());
        existingPatient.setEmergencyContactNumber(dto.getEmergencyContactNumber());

        existingPatient.setAllergies(dto.getAllergies());
        existingPatient.setChronicDiseases(dto.getChronicDiseases());
        existingPatient.setRemarks(dto.getRemarks());

        existingPatient.setUpdatedBy(dto.getUpdatedBy());

        Patient updatedPatient = patientRepository.save(existingPatient);

        return PatientMapper.toDTO(updatedPatient);
    }

    // ==========================================
    // SOFT DELETE PATIENT
    // ==========================================

    public void delete(Long id) {

        Patient patient = patientRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with ID : " + id));

        patient.setActive(false);

        patientRepository.save(patient);
    }
    
    // ==========================================
    // SEARCH PATIENTS
    // ==========================================

    public List<PatientDTO> searchPatients(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }

        return patientRepository.searchPatients(keyword.trim())
                .stream()
                .map(PatientMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ==========================================
    // GET PATIENT BY CODE
    // ==========================================

    public PatientDTO getByPatientCode(String patientCode) {

        Patient patient = patientRepository.findByPatientCode(patientCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with Code : " + patientCode));

        return PatientMapper.toDTO(patient);
    }

    // ==========================================
    // DASHBOARD
    // ==========================================

    public long getTotalPatients() {
        return patientRepository.countByActiveTrue();
    }

    public long getMalePatients() {
        return patientRepository.countByGenderIgnoreCaseAndActiveTrue("Male");
    }

    public long getFemalePatients() {
        return patientRepository.countByGenderIgnoreCaseAndActiveTrue("Female");
    }

    public long getTodayRegistrations() {

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();

        LocalDateTime end = today.plusDays(1).atStartOfDay();

        return patientRepository.countByRegistrationDateBetween(start, end);
    }

    public List<PatientDTO> getTodayPatients() {

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();

        LocalDateTime end = today.plusDays(1).atStartOfDay();

        return patientRepository
                .findByRegistrationDateBetween(start, end)
                .stream()
                .map(PatientMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ==========================================
    // PRIVATE METHODS
    // ==========================================

    private void validateDuplicatePhone(String phone, Long patientId) {

        if (phone == null || phone.isBlank()) {
            return;
        }

        List<Patient> activePatients = patientRepository.findByPhoneAndActiveTrue(phone);
        for (Patient existing : activePatients) {
            if (patientId == null || !existing.getId().equals(patientId)) {
                throw new DuplicateResourceException(
                        "Mobile number already exists : " + phone);
            }
        }
    }
}