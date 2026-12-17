package com.hospital.model;

import com.hospital.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class PharmacyReturn extends BaseEntity {

    private Long saleId;

    private Long saleItemId;

    private Long patientId;

    private String patientName;

    private String invoiceNumber;

    private String mobile;

    private String returnType;

    private String batchNo;

    private Integer returnedQty;

    private Double unitPrice;

    private Double gstPercent;

    private Double subtotal;

    private Double refundAmount;

    private String paymentMode;

    private String reason;

    private String returnNumber;

    private LocalDateTime returnDate;
    
    private String medicineName;
}