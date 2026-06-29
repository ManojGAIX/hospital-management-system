package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PhysioDashboardDTO;
import com.hospital.model.Patient;
import com.hospital.model.PhysioSession;
import com.hospital.repository.PatientRepository;
import com.hospital.service.PhysioSessionService;

@RestController
@RequestMapping("/api/physio")
@CrossOrigin(origins = "http://localhost:5173")
public class PhysioSessionController {

    @Autowired
    private PhysioSessionService service;
    
    @Autowired PatientRepository patientRepo;

    @GetMapping
    public List<PhysioSession> getAll() {
        return service.getAll();
    }

    @GetMapping("/dashboard")
    public PhysioDashboardDTO dashboard() {
        return service.getDashboard();
    }

    @PostMapping
    public PhysioSession create(
            @RequestBody PhysioSession session) {
        return service.save(session);
    }

    @PutMapping("/{id}")
    public PhysioSession update(
            @PathVariable Long id,
            @RequestBody PhysioSession session) {

        return service.update(id, session);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }	
    
    @GetMapping("/patients")
    public List<Patient> getPatients() {
        return patientRepo.findAll();
    }
}