package com.hospital.model;

import java.time.LocalDate;

import com.hospital.common.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Bed extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
    private String bedNumber; // e.g., "GW-01", "ICU-05"
    private String roomType;   // e.g., GENERAL, PRIVATE, ICU
    private String status;     // e.g., VACANT, OCCUPIED, CLEANING
    private Double pricePerDay;
    
 // =============================
 // TRANSIENT FIELDS
 // =============================

 @Transient
 private String patientName;

 @Transient
 private Long patientId;

 @Transient
 private String visitNumber;

 @Transient
 private LocalDate admissionDate;
}
