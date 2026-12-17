package com.hospital.controller;

import com.hospital.dto.BillDTO;
import com.hospital.dto.BillGenerateRequest;
import com.hospital.dto.InvoiceDetailsDTO;
import com.hospital.model.Invoice;
import com.hospital.repository.InvoiceRepository;
import com.hospital.service.BillingService;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;


@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "http://localhost:5173")
public class BillController {

    @Autowired
    private BillingService billingService;
    @Autowired private InvoiceRepository invoiceRepository;
    
    @GetMapping("/fetchDetails/{patientId}/{bedId}")
    public BillDTO fetchBillDeatils(
            @PathVariable Long patientId,
            @PathVariable Long bedId) { 

        return billingService.fetchInvoiceDetails(patientId, bedId);
    }

//    @GetMapping("/generate/{patientId}/{bedId}")
//    public BillDTO generateBill(
//            @PathVariable Long patientId,
//            @PathVariable Long bedId) { 
//
//        return billingService.calculateDetailedBill(patientId, bedId);
//    }
    
    @PostMapping("/generate")
    public ResponseEntity<BillDTO> generateBill(
            @RequestBody BillGenerateRequest request) {
    	

    	BillDTO dto = billingService.calculateDetailedBill(
                request.getVisitId(),
                request.getBedId(),
                request.getAdditionalCharges(),
                request.getSubtotal(),
                request.getDiscount(),
                request.getPaymentMode(),
                request.getIdempotencyKey());
    	
    	

        return ResponseEntity.ok(dto);
    }
    
    @GetMapping("/history")
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
    
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadInvoice(
            @PathVariable Long id
    ) throws IOException {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        // Example:
        // invoices/INV-2026-0001.pdf
        Path path = Paths.get(invoice.getPdfPath());

        if (!Files.exists(path)) {
            throw new RuntimeException("PDF file not found");
        }

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + path.getFileName().toString() + "\""
                )
                .body(resource);
    }
    
    @GetMapping("/{invoiceId}")
    public InvoiceDetailsDTO getInvoice(
            @PathVariable Long invoiceId) {

        return billingService
                .getInvoiceDetails(invoiceId);
    }
}