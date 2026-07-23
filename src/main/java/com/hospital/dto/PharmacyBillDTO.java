package com.hospital.dto;

import lombok.Data;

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

    private List<Item> items;

    @Data
    public static class Item {

        private Long medicineId;

        private String medicineName;

        private Integer quantity;

        private Double unitPrice;

        private Double gstPercent;

        private Double subtotal;
    }
}