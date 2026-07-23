package com.hospital.mapper;

import com.hospital.dto.PatientDTO;
import com.hospital.model.Patient;

public class PatientMapper {

    private PatientMapper() {
    }

    // ==========================================
    // DTO -> ENTITY
    // ==========================================

    public static Patient toEntity(PatientDTO dto) {

        if (dto == null) {
            return null;
        }

        Patient patient = new Patient();

        patient.setId(dto.getId());
        patient.setPatientCode(dto.getPatientCode());

        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setDateOfBirth(dto.getDateOfBirth());
        patient.setGender(dto.getGender());

        patient.setBloodGroup(dto.getBloodGroup());
        patient.setMaritalStatus(dto.getMaritalStatus());
        patient.setOccupation(dto.getOccupation());
        patient.setNationality(dto.getNationality());

        patient.setPhone(dto.getPhone());
        patient.setEmail(dto.getEmail());

        patient.setAddress(dto.getAddress());
        patient.setCity(dto.getCity());
        patient.setState(dto.getState());
        patient.setPincode(dto.getPincode());

        patient.setEmergencyContactName(dto.getEmergencyContactName());
        patient.setEmergencyContactNumber(dto.getEmergencyContactNumber());

        patient.setAllergies(dto.getAllergies());
        patient.setChronicDiseases(dto.getChronicDiseases());
        patient.setRemarks(dto.getRemarks());

        patient.setActive(dto.getActive());

        patient.setRegistrationDate(dto.getRegistrationDate());
        patient.setCreatedAt(dto.getCreatedAt());
        patient.setUpdatedAt(dto.getUpdatedAt());

        patient.setCreatedBy(dto.getCreatedBy());
        patient.setUpdatedBy(dto.getUpdatedBy());

        return patient;
    }

    // ==========================================
    // ENTITY -> DTO
    // ==========================================

    public static PatientDTO toDTO(Patient patient) {

        if (patient == null) {
            return null;
        }

        PatientDTO dto = new PatientDTO();

        dto.setId(patient.getId());
        dto.setPatientCode(patient.getPatientCode());

        dto.setName(patient.getName());
        dto.setAge(patient.getAge());
        dto.setDateOfBirth(patient.getDateOfBirth());
        dto.setGender(patient.getGender());

        dto.setBloodGroup(patient.getBloodGroup());
        dto.setMaritalStatus(patient.getMaritalStatus());
        dto.setOccupation(patient.getOccupation());
        dto.setNationality(patient.getNationality());

        dto.setPhone(patient.getPhone());
        dto.setEmail(patient.getEmail());

        dto.setAddress(patient.getAddress());
        dto.setCity(patient.getCity());
        dto.setState(patient.getState());
        dto.setPincode(patient.getPincode());

        dto.setEmergencyContactName(patient.getEmergencyContactName());
        dto.setEmergencyContactNumber(patient.getEmergencyContactNumber());

        dto.setAllergies(patient.getAllergies());
        dto.setChronicDiseases(patient.getChronicDiseases());
        dto.setRemarks(patient.getRemarks());

        dto.setActive(patient.getActive());

        dto.setRegistrationDate(patient.getRegistrationDate());
        dto.setCreatedAt(patient.getCreatedAt());
        dto.setUpdatedAt(patient.getUpdatedAt());

        dto.setCreatedBy(patient.getCreatedBy());
        dto.setUpdatedBy(patient.getUpdatedBy());

        return dto;
    }
}