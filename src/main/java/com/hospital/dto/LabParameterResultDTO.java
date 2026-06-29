package com.hospital.dto;

import lombok.Data;

@Data
public class LabParameterResultDTO {

    private Long id;

    private String testName;

    private String parameterName;

    private String unit;

    private String normalRange;

    private String remarks;

    private String resultValue;
}