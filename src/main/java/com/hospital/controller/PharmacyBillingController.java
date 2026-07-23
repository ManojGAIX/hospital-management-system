package com.hospital.controller;

import com.hospital.dto.PharmacyBillDTO;
import com.hospital.dto.PharmacyInvoiceResponse;
import com.hospital.dto.PharmacySaleReportDTO;
import com.hospital.model.PharmacySale;
import com.hospital.model.PharmacySaleItem;
import com.hospital.repository.PharmacySaleItemRepository;
import com.hospital.repository.PharmacySaleRepository;
import com.hospital.service.PharmacyBillingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pharmacy")
@CrossOrigin(origins = "http://localhost:5173")
public class PharmacyBillingController {
	
	// Pharmacy Billing

    @Autowired
    private PharmacyBillingService service;

    @Autowired
    private PharmacySaleRepository saleRepo;
    
    @Autowired PharmacySaleItemRepository itemRepo;

    @PostMapping("/save")
    public PharmacySale saveBill(
            @RequestBody PharmacyBillDTO dto
    ) {
        return service.saveBill(dto);
    }

    @GetMapping("/history")
    public List<PharmacySale> getHistory() {

        return saleRepo.findAll(
            Sort.by(Sort.Direction.DESC, "id")
        );
    }
    
    @GetMapping("/{id}")
    public PharmacyInvoiceResponse getInvoice(
            @PathVariable Long id) {

        PharmacySale invoice =
                saleRepo.findById(id)
                .orElseThrow(
                    () -> new RuntimeException("Invoice not found"));

        List<PharmacySaleItem> items =
                itemRepo.findBySaleId(id);

        return new PharmacyInvoiceResponse(
                invoice,
                items);
    }

    @GetMapping("/sales-report")
    public List<PharmacySaleReportDTO> getSalesReport() {
        return service.getSalesReport();
    }
}