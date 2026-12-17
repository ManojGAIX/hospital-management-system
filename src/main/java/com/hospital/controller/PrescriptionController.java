package com.hospital.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.PatientVisit;
import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionItem;
import com.hospital.repository.PatientVisitRepository;
import com.hospital.repository.PrescriptionRepository;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "http://localhost:5173")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository repo;
    
    @Autowired private PatientVisitRepository patientVisitRepo;

    @GetMapping
    public List<Prescription> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Prescription getById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Prescription not found"));
    }

    @GetMapping("/patient/{patientId}")
    public List<Prescription> getByPatient(
            @PathVariable Long patientId) {
        return repo.findByPatientIdOrderByIdDesc(patientId);
    }

    
    @PostMapping
    public Prescription create(
            @RequestBody Prescription prescription
    ) {

        PatientVisit visit = patientVisitRepo
                .findById(prescription.getVisitId())
                .orElseThrow(() ->
                        new RuntimeException("Visit not found"));

        prescription.setVisitNumber(
                visit.getVisitNumber()
        );

        prescription.setVisitId(
                visit.getId()
        );

        prescription.setPatientId(
                visit.getPatientId()
        );

        prescription.setPrescriptionDate(
                LocalDate.now()
        );

        // Important
        prescription.getItems().forEach(item ->
                item.setPrescription(prescription));

        return repo.save(prescription);
    }

    @PutMapping("/{id}")
    public Prescription update(
            @PathVariable Long id,
            @RequestBody Prescription updated) {

        Prescription existing = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Prescription not found"));

        existing.setPatientName(updated.getPatientName());
        existing.setDoctorName(updated.getDoctorName());
        existing.setNotes(updated.getNotes());

        existing.getItems().clear();

        if (updated.getItems() != null) {

            for (PrescriptionItem item : updated.getItems()) {

                item.setId(null); // create fresh children

                item.setPrescription(existing);

                existing.getItems().add(item);
            }
        }

        return repo.save(existing);
    }
    
    @GetMapping("/visit/{visitId}")
    public List<Prescription> getByVisit(
            @PathVariable Long visitId
    ) {
        return repo.findByVisitIdAndBilledFalse(visitId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}