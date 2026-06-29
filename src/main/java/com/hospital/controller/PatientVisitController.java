package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.PatientVisit;
import com.hospital.repository.PatientVisitRepository;

@RestController
@RequestMapping("/api/visits")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientVisitController {

    @Autowired
    private PatientVisitRepository repo;

    @GetMapping("/active/{patientId}")
    public List<PatientVisit> getActiveVisits(
            @PathVariable Long patientId
    ) {

        return repo.findByPatientIdAndStatusOrderByIdDesc(
                patientId,
                "ACTIVE"
        );
    }
}