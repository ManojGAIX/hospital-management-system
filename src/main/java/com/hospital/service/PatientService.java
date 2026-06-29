package com.hospital.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.PatientDTO;
import com.hospital.exceptionHandler.ResourceNotFoundException;
import com.hospital.mapper.PatientMapper;
import com.hospital.model.Appointment;
import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;
    
    @Autowired PatientRepository patientRepository;	

    // ✅ SAVE
    public PatientDTO save(PatientDTO dto) {

        // Convert DTO → Entity
        Patient p = PatientMapper.toEntity(dto);

        // 🔹 Handle Appointment relationship
        if (p.getAppointments() != null) {
            List<Appointment> list = p.getAppointments();
            p.setAppointments(new ArrayList<>());

            for (Appointment a : list) {
                p.addAppointment(a); // sets patient
            }
        }
        
     // =========================
        // REGISTRATION DATE
        // =========================

        p.setRegistrationDate(LocalDateTime.now());

        Patient saved = repo.save(p);

        // =========================
        // AUTO GENERATE PRN
        // =========================

        String prn = "PRN" + String.format("%04d", saved.getId());

        saved.setPatientCode(prn);

        saved = repo.save(saved);

        return PatientMapper.toDTO(saved);
    }
    
    public PatientDTO update(Long id, PatientDTO dto) {

        // 🔍 Fetch existing patient
        Patient existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        // 🔄 Update fields (DO NOT create new object)
        existing.setName(dto.getName());
        existing.setAge(dto.getAge());
        existing.setGender(dto.getGender());
        existing.setPhone(dto.getPhone());

        existing.setDateOfBirth(dto.getDateOfBirth());
        existing.setEmail(dto.getEmail());
        existing.setAddress(dto.getAddress());
        existing.setCity(dto.getCity());
        existing.setState(dto.getState());
        existing.setPincode(dto.getPincode());
        existing.setRegistrationDate(dto.getRegistrationDate());
        
        // ⚠️ Optional: handle relationships (skip for now if using simple DTO)
        // If later you add AppointmentDTO, then update here

        Patient updated = repo.save(existing);

        // 🔁 Convert back to DTO
        return PatientMapper.toDTO(updated);
    }

    // ✅ GET ALL
    public List<PatientDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(PatientMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ✅ GET BY ID
    public PatientDTO getById(Long id) {
        Patient p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        return PatientMapper.toDTO(p);
    }

    // ✅ DELETE
    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    
}