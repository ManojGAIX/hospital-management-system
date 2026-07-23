package com.hospital.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class BillDTO {

    private String patientName;
    
    private Long visitId;
    
    private String visitNumber;

    private String invoiceNumber;

    private List<LineItem> labItems;

    private List<LineItem> medicineItems;

    private Double consultationFee;

    private Double bedCharge;

    private Double discount;
    
    private Double subtotal;

    private Double totalAmount;
    
    private String paymentMode;
    
    private Double admissionFee;
    
    private List<AdditionalChargeDTO> additionalCharges;
    
    private List<LineItem> physioItems;

    private List<LineItem> opdItems;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LineItem {

        private String name;

        private Double unitPrice;

        private Integer quantity;

        private Double subtotal;
    }
}