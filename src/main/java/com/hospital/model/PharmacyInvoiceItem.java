package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pharmacy_invoice_items")
@Data
public class PharmacyInvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long invoiceId;

    private String medicineName;

    private String batchNo;

    private LocalDate expiryDate;

    private Integer quantity;

    private Double unitPrice;

    private Double gstPercent;

    private Double subtotal;
}
