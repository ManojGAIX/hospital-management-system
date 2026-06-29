package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "scan_reports")
@Data
public class ScanReport {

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