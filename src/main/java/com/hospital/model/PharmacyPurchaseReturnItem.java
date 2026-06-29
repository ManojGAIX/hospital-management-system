package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pharmacy_purchase_return_items")
@Data
public class PharmacyPurchaseReturnItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long purchaseReturnId;

    private Long medicineId;

    private String medicineName;

    private String batchNo;

    private Integer returnQty;

    private Double purchaseRate;

    private Double amount;
}