package com.hospital.controller;

import com.hospital.model.SupplierMaster;
import com.hospital.service.SupplierMasterService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin(origins = "http://localhost:5173")
public class SupplierMasterController {

    @Autowired
    private SupplierMasterService service;

    @GetMapping
    public List<SupplierMaster> getAll() {
        return service.getAll();
    }

    @PostMapping
    public SupplierMaster save(
            @RequestBody SupplierMaster supplier
    ) {
        return service.save(supplier);
    }

    @PutMapping("/{id}")
    public SupplierMaster update(
            @PathVariable Long id,
            @RequestBody SupplierMaster supplier
    ) {
        return service.update(id, supplier);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {
        service.delete(id);
    }
}