package com.hospital.dto;

import lombok.Data;

@Data
public class PrescriptionItemDTO {

    private Long medicineId;

    private String medicineName;

    private Double price;

    private Integer quantity;

    private String dosage;

    private Integer days;

    private String instructions;

    private Boolean morning;

    private Boolean afternoon;

    private Boolean night;

    private String foodInstruction;

    private String remarks;
}