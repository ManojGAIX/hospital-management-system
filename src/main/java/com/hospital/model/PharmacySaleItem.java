package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PharmacySaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // SALE
    // =========================

    private Long saleId;

    // =========================
    // MEDICINE
    // =========================

    private Long medicineId;

    private String medicineName;

    // =========================
    // BILLING
    // =========================

    private Integer quantity;

    private Double unitPrice;

    private Double gstPercent;

    private Double subtotal;
    
    private String batchNo;

    private LocalDate expiryDate;
}