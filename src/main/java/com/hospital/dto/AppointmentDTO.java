package com.hospital.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {

    private Long id;

    @NotBlank(message = "Date is required")
    private String date;

    @NotBlank(message = "Doctor Name is required")
    private String doctorName;

    private String status;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    private String patientName;
    private String visitNumber;
    private String visitType;
    private Integer queueNumber;

    private Double registrationFee;
    private Double consultationFee;
    private String paymentMode;
    private LocalDateTime paymentDate;
    private String idempotencyKey;
}
