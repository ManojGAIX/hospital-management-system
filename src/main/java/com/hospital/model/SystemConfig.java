package com.hospital.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "system_configs")
@Data
public class SystemConfig {
    @Id
    private String configKey; // e.g., "CONSULTATION_FEE"
    @Column(columnDefinition = "TEXT")
    private String configValue; // e.g., "1200.0"
    private String category; // BILLING, OPD, IPD, LAB, PHARMACY
}

