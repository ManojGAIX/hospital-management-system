package com.hospital.dto;

import lombok.Data;

@Data
public class LabResultDTO {

    private String parameterName;

    private String resultValue;

    private String normalRange;
    
    private Double minValue;

    private Double maxValue;

    private String unit;
}