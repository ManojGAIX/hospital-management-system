package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "lab_parameter_master")
@Data
public class LabParameterMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String testName;

    private String parameterName;

    private String unit;

    private String normalRange;
    
    private Double minValue;

    private Double maxValue;

    private String remarks;
}
