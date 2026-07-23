package com.hospital.model;
import jakarta.validation.constraints.*;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String date;
    private String doctorName;
    private String status;
    
    private Long visitId;
    private String visitNumber;
    private String visitType;
    private Integer queueNumber;

    private String paymentMode;
    private Double registrationFee;
    private Double consultationFee;
    
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}