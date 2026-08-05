package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "scan_reports")
@Data
@EqualsAndHashCode(callSuper = true)
public class ScanReport extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    
    private Long visitId;

    private String visitNumber;

    private String patientName;

    private String reportType;

    private String fileName;

    private String uploadDate;
    
    private String status;
}