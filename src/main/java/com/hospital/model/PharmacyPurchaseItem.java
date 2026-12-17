package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = "pharmacy_purchase_items")
@EqualsAndHashCode(callSuper = true)
public class PharmacyPurchaseItem extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long purchaseId;

    private Long medicineId;

    private String medicineName;

    private String batchNo;

    private String barcode;

    private LocalDate expiryDate;

    private Integer quantity;

    private Integer freeQuantity;

    private Double purchaseRate;

    private Double mrp;

    private Double gstPercent;

    private Double discountPercent;

    private String hsnCode;

    private Double amount;
}