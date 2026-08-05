package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class PharmacySaleItem extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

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