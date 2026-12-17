package com.hospital.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PharmacyPurchaseDTO {

    private String grnNumber;

    private Long supplierId;

    private String supplierName;

    private String billNumber;

    private LocalDate billDate;

    private String poNumber;

    private String challanNumber;

    private String paymentMode;

    private Double subtotal;

    private Double gstAmount;

    private Double discountAmount;

    private Double totalAmount;

    private List<Item> items;

    @Data
    public static class Item {

        private Long medicineId;

        private String medicineName;

        private String batchNo;

        private LocalDate expiryDate;

        private String barcode;

        private Integer quantity;

        private Integer freeQuantity;

        private Double purchaseRate;

        private Double mrp;

        private Double gstPercent;

        private Double discountPercent;

        private String hsnCode;

        private Double amount;
    }
}