package com.hospital.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PharmacyPurchaseReturnDTO {

    private String returnNumber;

    private LocalDate returnDate;

    private Long supplierId;

    private String supplierName;

    private String grnNumber;

    private Double totalAmount;

    private String remarks;

    private List<Item> items;

    @Data
    public static class Item {

        private Long medicineId;

        private String medicineName;

        private String batchNo;

        private Integer returnQty;

        private Double purchaseRate;

        private Double amount;
    }
}