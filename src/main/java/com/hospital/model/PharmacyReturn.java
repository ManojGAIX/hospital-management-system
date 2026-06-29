package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class PharmacyReturn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long saleItemId;

    private String medicineName;

    private Integer returnedQty;

    private Double refundAmount;

    private LocalDateTime returnDate;
}