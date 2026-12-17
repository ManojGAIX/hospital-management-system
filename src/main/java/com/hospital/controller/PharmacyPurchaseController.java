package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public PharmacyPurchase save(
            @RequestBody PharmacyPurchaseDTO dto) {
        return service.savePurchase(dto);
    }

    @PostMapping("/drafts")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public PharmacyPurchase saveDraft(@RequestBody PharmacyPurchaseDTO dto) {
        return service.saveDraft(dto);
    }

    @PostMapping("/{id}/post")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public PharmacyPurchase post(@PathVariable Long id) {
        return service.postPurchase(id);
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public PharmacyPurchase cancel(@PathVariable Long id) {
        return service.cancelPurchase(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public PharmacyPurchase update(
            @PathVariable Long id,
            @RequestBody PharmacyPurchaseDTO dto) {

        return service.updatePurchase(id, dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public List<PharmacyPurchase> getAll() {

        return repo.findAll();
    }
    
//    @GetMapping
//    public List<PharmacyPurchase> getAllPurchases() {
//        return repo.findAll();
//    }

    @GetMapping("/{id}/items")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public List<PharmacyPurchaseItem> getItems(
            @PathVariable Long id) {

        return itemRepo.findByPurchaseId(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public void deletePurchase(
            @PathVariable Long id) {
        service.deleteDraft(id);
    }
}