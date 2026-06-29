package com.hospital.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PrescriptionDTO {

    private Long patientId;

    private Long visitId;

    private String visitNumber;

    private String patientName;

    private String doctorName;

    private String notes;

    private LocalDate prescriptionDate;

    private List<PrescriptionItemDTO> items;
}