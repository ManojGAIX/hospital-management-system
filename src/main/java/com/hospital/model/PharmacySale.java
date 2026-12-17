package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

import com.hospital.common.BaseEntity;
import com.hospital.enums.PaymentMode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class PharmacySale extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private String invoiceNumber;

    // =========================
    // PATIENT
    // =========================

    private Long patientId;

    private Long visitId;

    private String patientName;

    private String mobile;

    // =========================
    // BILLING
    // =========================

    private Double subtotal;

    private Double discount;

    private Double gstAmount;

    private Double finalAmount;

    // =========================
    // DATE
    // =========================

    private LocalDateTime saleDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode", length = 30, columnDefinition = "VARCHAR(30)")
    private PaymentMode paymentMode;

    private Double cashAmount;

    private Double upiAmount;

    private Double cardAmount;

    @Column(name = "idempotency_key", length = 100)
    private String idempotencyKey;

    private String issueCategory;

    private String creditPersonName;

    private String creditRemarks;
}