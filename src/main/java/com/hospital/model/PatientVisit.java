package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class PatientVisit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitNumber;

    private Long patientId;
    
    private String patientName;

    private LocalDate visitDate;

    private String visitType; // OP / IP

    private String doctorName;

    private String symptoms;

    private String status;
    
    private String mobile;

    // getters setters
}
