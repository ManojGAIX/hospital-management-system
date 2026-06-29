package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PharmacyPurchaseReturnDTO;
import com.hospital.model.PharmacyPurchaseReturn;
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
}