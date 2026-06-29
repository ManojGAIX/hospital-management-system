package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

import com.hospital.enums.PaymentMode;

@Entity
@Data
public class ProcedureBill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String billNo;

    private Long patientId;

    private Long visitId;

    private String patientName;

    private String mobile;

    private Double subtotal;

    private Double discount;

    private Double finalAmount;

    private LocalDateTime billDate;
    
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
    
}