package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

import com.hospital.common.BaseEntity;
import com.hospital.enums.PaymentMode;

@Entity
@Table(name = "invoices")
@Data
@EqualsAndHashCode(callSuper = true)
public class Invoice extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private String invoiceNumber;

    private Long patientId;
    
    private Long visitId;
    
    private String mobileNo;

    private String visitNumber;

    private String patientName;
    
    private Double subtotal;
    
    private Double discount;

    private Double totalAmount;

    private LocalDateTime invoiceDate;

    private String pdfPath;
    
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    @Column(name = "idempotency_key", length = 100)
    private String idempotencyKey;
}