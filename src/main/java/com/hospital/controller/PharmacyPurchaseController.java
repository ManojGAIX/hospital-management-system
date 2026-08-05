package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.PharmacyPurchaseDTO;
import com.hospital.model.PharmacyPurchase;
import com.hospital.model.PharmacyPurchaseItem;
import com.hospital.repository.PharmacyPurchaseItemRepository;
import com.hospital.repository.PharmacyPurchaseRepository;
import com.hospital.service.PharmacyPurchaseService;

@RestController
@RequestMapping("/api/pharmacy-purchase")
@CrossOrigin(origins = "http://localhost:5173")
public class PharmacyPurchaseController {

    @Autowired
    private PharmacyPurchaseService service;

    @Autowired
    private PharmacyPurchaseRepository repo;
    
    @Autowired PharmacyPurchaseItemRepository itemRepo;

    @PostMapping
    public PharmacyPurchase save(
            @RequestBody PharmacyPurchaseDTO dto) {
    	System.out.println("SAVE API CALLED");
        return service.savePurchase(dto);
    }

    @PutMapping("/{id}")
    public PharmacyPurchase update(
            @PathVariable Long id,
            @RequestBody PharmacyPurchaseDTO dto) {

        return service.updatePurchase(id, dto);
    }

    @GetMapping
    public List<PharmacyPurchase> getAll() {

        return repo.findAll();
    }
    
//    @GetMapping
//    public List<PharmacyPurchase> getAllPurchases() {
//        return repo.findAll();
//    }

    @GetMapping("/{id}/items")
    public List<PharmacyPurchaseItem> getItems(
            @PathVariable Long id) {

        return itemRepo.findByPurchaseId(id);
    }

    @DeleteMapping("/{id}")
    public void deletePurchase(
            @PathVariable Long id) {

    	repo.deleteById(id);
    }
}