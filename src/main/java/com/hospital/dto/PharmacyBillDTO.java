package com.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PharmacyBillDTO {

    private Long patientId;
    
    private Long visitId;

    private String patientName;

    private String mobile;

    private Double subtotal;

    private Double discount;

    private Double gstAmount;

    private Double finalAmount;
    
    private String paymentMode;

    private Double cashAmount;

    private Double upiAmount;

    private Double cardAmount;

    private String idempotencyKey;

    private String issueCategory;

    private String creditPersonName;

    private String creditRemarks;

    private List<Item> items;

    @Data
    public static class Item {

        private Long medicineId;

        private String medicineName;

        private Integer quantity;

        private Double unitPrice;

        private Double gstPercent;

        private Double subtotal;
        
        private String batchNo;

        private LocalDate expiryDate;
    }
}