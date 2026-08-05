package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "pharmacy_invoice_items")
@Data
@EqualsAndHashCode(callSuper = true)
public class PharmacyInvoiceItem extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long invoiceId;

    private String medicineName;

    private String batchNo;

    private LocalDate expiryDate;

    private Integer quantity;

    private Double unitPrice;

    private Double gstPercent;

    private Double subtotal;
}
