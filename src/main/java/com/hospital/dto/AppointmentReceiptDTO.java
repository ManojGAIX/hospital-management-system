package com.hospital.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AppointmentReceiptDTO {

    private Long appointmentId;

    private Long patientId;

    private String patientName;

    private String doctorName;

    private String visitNumber;

    private Double registrationFee;

    private Double consultationFee;

    private LocalDateTime paymentDate;

    private String visitType;

    private Integer queueNumber;
}
