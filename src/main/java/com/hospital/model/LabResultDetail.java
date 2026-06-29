package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "lab_result_details")
@Data
public class LabResultDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long labTestId;

    private String parameterName;

    private String resultValue;

    private String unit;

    private String normalRange;
}
