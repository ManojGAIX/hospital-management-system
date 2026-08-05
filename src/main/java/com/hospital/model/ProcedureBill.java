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
public class ProcedureBill extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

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