package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "medicines")
@Data
@EqualsAndHashCode(callSuper = true)
public class Medicine extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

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

    private String barcode;

    private String genericName;

    private String itemCode;

    private String hsnCode;

    private Double gstPercent = 0.0;

    private String category;

    private String unit;

    private String supplier;

    private LocalDate manufacturingDate;

    private Double purchasePrice;

    private Double mrp;

    private Integer reorderLevel;

    private String status = "Active";

    private String rackLocation;

    private String remarks;

    public boolean hasActiveStatus() {
        return status == null || status.isBlank() || "ACTIVE".equalsIgnoreCase(status.trim());
    }

//    private LocalDate createdDate = LocalDate.now();
//
//    private String updatedBy = "Admin";
}
