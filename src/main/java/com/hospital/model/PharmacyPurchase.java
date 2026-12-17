package com.hospital.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = "pharmacy_purchase")
@EqualsAndHashCode(callSuper = true)
public class PharmacyPurchase extends BaseEntity{
	
	// GRN GOODS RECIEPT NOTE

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private String grnNumber;

    private String grnType;

    private String poNumber;

    private LocalDate poDate;

    private String supplierName;

    private Long supplierId;

    private String billNumber;

    private LocalDate billDate;

    private String challanNumber;

    private LocalDate challanDate;

    private String gatePassNo;

    private Double billAmount;

    private Double subtotal;

    private Double gstAmount;

    private Double discount;

    private Double finalAmount;

    private String remarks;

    private LocalDateTime createdDate;

    @Column(length = 20)
    private String status = "POSTED";

    private LocalDateTime postedAt;

    private LocalDateTime cancelledAt;
}