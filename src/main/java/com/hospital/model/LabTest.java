package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "lab_tests")
@Data
@EqualsAndHashCode(callSuper = true)
public class LabTest extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long patientId;
    
    private Long visitId;
    
    private String visitNumber;

    private String patientName;

    private String testName;

    private Double amount;

    @Column(length = 5000)
    private String result;

    private String testDate;

    private String status; // ORDERED, COMPLETED

    private String reportUrl;

    private String resultDate;

    private String paymentMode;

    @Column(nullable = false)
    private Boolean billed = false;
}