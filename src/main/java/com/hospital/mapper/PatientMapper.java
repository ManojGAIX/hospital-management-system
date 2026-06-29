package com.hospital.mapper;

import com.hospital.dto.PatientDTO;
import com.hospital.model.Patient;

public class PatientMapper {

    // DTO → Entity

    public static Patient toEntity(PatientDTO dto) {

        Patient p = new Patient();

        p.setId(dto.getId());
        p.setPatientCode(dto.getPatientCode());
        p.setName(dto.getName());
        p.setAge(dto.getAge());
        p.setGender(dto.getGender());
        p.setPhone(dto.getPhone());

        // =====================================
        // NEW FIELDS
        // =====================================

        p.setDateOfBirth(dto.getDateOfBirth());
        p.setEmail(dto.getEmail());
        p.setAddress(dto.getAddress());
        p.setCity(dto.getCity());
        p.setState(dto.getState());
        p.setPincode(dto.getPincode());
        p.setRegistrationDate(dto.getRegistrationDate());

        return p;
    }

    // Entity → DTO

    public static PatientDTO toDTO(Patient p) {

        PatientDTO dto = new PatientDTO();

        dto.setId(p.getId());
        dto.setPatientCode(p.getPatientCode());
        dto.setName(p.getName());
        dto.setAge(p.getAge());
        dto.setGender(p.getGender());
        dto.setPhone(p.getPhone());

        // =====================================
        // NEW FIELDS
        // =====================================

        dto.setDateOfBirth(p.getDateOfBirth());
        dto.setEmail(p.getEmail());
        dto.setAddress(p.getAddress());
        dto.setCity(p.getCity());
        dto.setState(p.getState());
        dto.setPincode(p.getPincode());
        dto.setRegistrationDate(p.getRegistrationDate());

        return dto;
    }
}