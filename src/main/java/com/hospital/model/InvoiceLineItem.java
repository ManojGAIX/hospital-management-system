package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class InvoiceLineItem extends BaseEntity{

//    @Id
//    @GeneratedValue
//    private Long id;

    private Long invoiceId;

    private String itemType;

    private String itemName;

    private Double unitPrice;

    private Integer quantity;

    private Double subtotal;
}
