package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "bills")
@Data
@EqualsAndHashCode(callSuper = true)
public class Bill extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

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