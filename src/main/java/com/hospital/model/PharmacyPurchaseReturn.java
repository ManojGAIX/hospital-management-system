package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pharmacy_purchase_return")
@Data
public class PharmacyPurchaseReturn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String returnNumber;

    private LocalDate returnDate;

    private Long supplierId;

    private String supplierName;

    private String grnNumber;

    private Double totalAmount;

    private String remarks;
}