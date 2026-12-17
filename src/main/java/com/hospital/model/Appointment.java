package com.hospital.model;
import jakarta.validation.constraints.*;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Appointment extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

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
    
    @Column(name = "idempotency_key", length = 100)
    private String idempotencyKey;
    
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}