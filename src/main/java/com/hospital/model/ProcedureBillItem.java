package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProcedureBillItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long billId;

    private String procedureName;

    private Integer quantity;

    private Double unitPrice;

    private Double amount;
}