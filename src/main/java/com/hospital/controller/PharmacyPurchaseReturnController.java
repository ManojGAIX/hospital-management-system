package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PharmacyPurchaseReturnDTO;
import com.hospital.model.PharmacyPurchaseReturn;
import com.hospital.model.PharmacyPurchaseReturnItem;
import com.hospital.service.PharmacyPurchaseReturnService;

@RestController
@RequestMapping("/api/purchase-returns")
@CrossOrigin(origins = "http://localhost:5173")
public class PharmacyPurchaseReturnController {

    @Autowired
    private PharmacyPurchaseReturnService service;

    @PostMapping
    public String save(
            @RequestBody
            PharmacyPurchaseReturnDTO dto) {

        service.saveReturn(dto);

        return "Purchase Return Saved";
    }

    @GetMapping
    public List<PharmacyPurchaseReturn> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}/items")
    public List<PharmacyPurchaseReturnItem> getItems(@PathVariable Long id) {
        return service.getItems(id);
    }

    @PutMapping("/{id}")
    public String update(
            @PathVariable Long id,
            @RequestBody PharmacyPurchaseReturnDTO dto) {
        service.updateReturn(id, dto);
        return "Purchase Return Updated";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteReturn(id);
        return "Purchase Return Deleted";
    }
}