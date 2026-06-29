package com.hospital.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProcedureBillDTO {
	
	private Long id;

    private Long patientId;

    private Long visitId;

    private String patientName;

    private String mobile;

    private Double subtotal;

    private Double discount;

    private Double finalAmount;
    
    private String paymentMode;

    private List<Item> items;

    @Data
    public static class Item {

        private String procedureName;

        private Integer quantity;

        private Double unitPrice;

        private Double amount;
    }
}