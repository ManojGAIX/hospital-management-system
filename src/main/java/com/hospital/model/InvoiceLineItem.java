package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class InvoiceLineItem {

    @Id
    @GeneratedValue
    private Long id;

    private Long invoiceId;

    private String itemType;

    private String itemName;

    private Double unitPrice;

    private Integer quantity;

    private Double subtotal;
}
