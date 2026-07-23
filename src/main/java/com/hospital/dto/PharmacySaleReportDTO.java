package com.hospital.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PharmacySaleReportDTO {

    private String invoiceNumber;

    private Long patientId;

    private String patientName;

    private String mobile;

    private LocalDateTime saleDate;

    private String medicineName;

    private Integer quantity;

    private Double unitPrice;

    private Double subtotal;

    private String batchNo;

    private LocalDate expiryDate;
}
