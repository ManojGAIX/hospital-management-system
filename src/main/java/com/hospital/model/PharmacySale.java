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
    private PaymentMode paymentMode;

    private Double cashAmount;

    private Double upiAmount;

    private Double cardAmount;
}