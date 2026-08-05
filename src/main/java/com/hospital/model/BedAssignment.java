package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class BedAssignment extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
    private Long patientId;
    private Long visitId;
    private String visitNumber;
    private String patientName;
    private Long bedId;
    private LocalDate admissionDate;
    private LocalDate dischargeDate; // Null if currently occupied
}
