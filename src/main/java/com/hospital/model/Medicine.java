package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "medicines")
@Data
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicineName;

    private String manufacturer;

    private Double price;

    private Integer stockQuantity;

    private String dosageType;
    
    @Column(nullable = false, columnDefinition = "int default 10")
    private Integer minimumStockLevel = 10;
    
    private LocalDate expiryDate;
    
    private String batchNo;
    
    private String billNumber;
}
