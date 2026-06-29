package com.hospital.dto;

import lombok.Data;

@Data
public class AppointmentPaymentDTO {

    private Long appointmentId;

    private Long patientId;

    private String chargeName;

    private Double amount;

    private String paymentStatus;
    
    private String paymentMode;
}
