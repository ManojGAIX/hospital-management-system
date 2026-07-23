package com.hospital.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PatientDTO;
import com.hospital.response.ApiResponse;
import com.hospital.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ==========================================
    // CREATE PATIENT
    // ==========================================

    @PostMapping
    public ResponseEntity<ApiResponse<PatientDTO>> createPatient(
            @Valid @RequestBody PatientDTO patientDTO) {

        PatientDTO savedPatient = patientService.save(patientDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Patient registered successfully.",
                        savedPatient));
    }

    // ==========================================
    // GET ALL PATIENTS
    // ==========================================

    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientDTO>>> getAllPatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patients fetched successfully.",
                        patientService.getAll()));
    }

    // ==========================================
    // GET PATIENT BY ID
    // ==========================================

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientDTO>> getPatientById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient fetched successfully.",
                        patientService.getById(id)));
    }

    // ==========================================
    // GET PATIENT BY CODE
    // ==========================================

    @GetMapping("/code/{patientCode}")
    public ResponseEntity<ApiResponse<PatientDTO>> getPatientByCode(
            @PathVariable String patientCode) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient fetched successfully.",
                        patientService.getByPatientCode(patientCode)));
    }

    // ==========================================
    // SEARCH PATIENTS
    // ==========================================

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PatientDTO>>> searchPatients(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Search completed successfully.",
                        patientService.searchPatients(keyword)));
    }

    // ==========================================
    // UPDATE PATIENT
    // ==========================================

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientDTO>> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientDTO patientDTO) {

        PatientDTO updatedPatient =
                patientService.update(id, patientDTO);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient updated successfully.",
                        updatedPatient));
    }

    // ==========================================
    // DELETE PATIENT (SOFT DELETE)
    // ==========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePatient(
            @PathVariable Long id) {

        patientService.delete(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patient deleted successfully.",
                        null));
    }

    // ==========================================
    // DASHBOARD APIs
    // ==========================================

    @GetMapping("/dashboard/count")
    public ResponseEntity<ApiResponse<Long>> totalPatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Total Patients",
                        patientService.getTotalPatients()));
    }

    @GetMapping("/dashboard/male")
    public ResponseEntity<ApiResponse<Long>> malePatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Male Patients",
                        patientService.getMalePatients()));
    }

    @GetMapping("/dashboard/female")
    public ResponseEntity<ApiResponse<Long>> femalePatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Female Patients",
                        patientService.getFemalePatients()));
    }

    @GetMapping("/dashboard/today")
    public ResponseEntity<ApiResponse<Long>> todayRegistrations() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Today's Registrations",
                        patientService.getTodayRegistrations()));
    }

    @GetMapping("/dashboard/today/list")
    public ResponseEntity<ApiResponse<List<PatientDTO>>> todayPatients() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Today's Registered Patients",
                        patientService.getTodayPatients()));
    }
}