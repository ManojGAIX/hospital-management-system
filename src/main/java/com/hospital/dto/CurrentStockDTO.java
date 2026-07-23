package com.hospital.dto;

import lombok.Data;

@Data
public class CurrentStockDTO {

    private Long medicineId;

    private String medicineName;

    private String batchNo;

    private String expiryDate;

    private Integer stockQty;

    private Double purchaseRate;

    private Double mrp;

    private Double stockValue;

    private String itemCode;

    private Double gstPercent;
}