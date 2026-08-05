package com.hospital.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "prescriptions")
@Data
@EqualsAndHashCode(callSuper = true)
public class Prescription extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private Long visitId;

    private String visitNumber;

    private String patientName;

    private String doctorName;

    private String notes;

    private LocalDate prescriptionDate;

    private Boolean billed = false;

    @OneToMany(
    	    mappedBy = "prescription",
    	    cascade = CascadeType.ALL,
    	    orphanRemoval = true
    	)
    	@JsonManagedReference
    	private List<PrescriptionItem> items = new ArrayList<>();
}