package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PatientProfileDTO;
import com.hospital.service.PatientProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patientprofile")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PatientProfileController {

    private final PatientProfileService service;

    @GetMapping("/{patientId}")
    public PatientProfileDTO getProfile(
            @PathVariable Long patientId) {

        return service.getProfile(patientId);
    }
}
