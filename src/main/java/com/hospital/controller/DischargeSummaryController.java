package com.hospital.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hospital.model.DischargeSummary;
import com.hospital.repository.DischargeSummaryRepository;

@RestController
@RequestMapping("/api/discharge-summaries")
@CrossOrigin(origins = "*")
public class DischargeSummaryController {

    @Autowired
    private DischargeSummaryRepository repo;

    @GetMapping
    public List<DischargeSummary> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public DischargeSummary getById(@PathVariable Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Discharge Summary not found with id: " + id));
    }

    @GetMapping("/patient/{patientId}")
    public List<DischargeSummary> getByPatientId(@PathVariable Long patientId) {
        return repo.findByPatientId(patientId);
    }

    @PostMapping
    public DischargeSummary create(@RequestBody DischargeSummary summary) {
        return repo.save(summary);
    }

    @PutMapping("/{id}")
    public DischargeSummary update(@PathVariable Long id, @RequestBody DischargeSummary summary) {
        summary.setId(id);
        return repo.save(summary);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
