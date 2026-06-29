package com.hospital.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class PhysioSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private Long visitId;

    private String patientName;

    private String therapistName;

    private String therapyType;

    private LocalDate sessionDate;

    private String exercises;

    private String romProgress;

    private String painScore;

    private String remarks;

    private String status; // PENDING, COMPLETED, CANCELLED

    private Double sessionFees;
 
    private Long appointmentId;
    private String diagnosis;
    private String doctorName;
    private Integer numberOfSessions;
    private Integer completedSessions;
    private String nextReviewDate;
    private Boolean billed = false;
}

