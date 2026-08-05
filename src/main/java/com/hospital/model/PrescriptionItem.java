package com.hospital.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "prescription_items")
@Data
@EqualsAndHashCode(callSuper = true)
public class PrescriptionItem extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long medicineId;

    private String medicineName;

    private Double price;

    private Integer quantity;

    private String dosage;

    private Integer days;

    private String instructions;

    private Boolean morning = false;

    private Boolean afternoon = false;

    private Boolean night = false;

    private String foodInstruction;

    private String remarks;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id")
    @JsonBackReference
    private Prescription prescription;
}