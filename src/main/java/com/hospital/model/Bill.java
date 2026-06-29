package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bills")
@Data
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private String patientName;

    private Double consultationFee;

    private Double medicineAmount;

    private Double xrayFee;

    private Double physiotherapyFee;

    private Double totalAmount;

    private String paymentStatus;

    private String invoiceNumber;
}