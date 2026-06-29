package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PatientDTO;
import com.hospital.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/patients")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    @Autowired
    private PatientService service;

    // ✅ Test API
    @GetMapping("/test")
    public String test() {
        return "Working";
    }

    // ✅ CREATE
    @PostMapping
    public PatientDTO create(@Valid @RequestBody PatientDTO dto) {
        return service.save(dto);
    }

    // ✅ GET ALL
    @GetMapping
    public List<PatientDTO> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public PatientDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public PatientDTO update(@PathVariable Long id,
                             @Valid @RequestBody PatientDTO dto) {
        return service.update(id, dto);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }
}