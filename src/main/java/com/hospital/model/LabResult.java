package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "lab_results")
@Data
public class LabResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long labTestId;

    private String parameterName;

    private String resultValue;

    private String normalRange;

    private String unit;
}