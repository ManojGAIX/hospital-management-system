package com.hospital.model;

import java.time.LocalDateTime;

import com.hospital.enums.PaymentMode;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "appointment_payments")
@Data
public class AppointmentPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long appointmentId;

    private Long patientId;

    private String chargeName;

    private Double amount;

    private String paymentStatus;

    private LocalDateTime paymentDate;
    
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
}