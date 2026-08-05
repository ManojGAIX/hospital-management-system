package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "privileges")
@Data
@EqualsAndHashCode(callSuper = true)
public class Privilege  extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // PATIENT, BILLING, PHARMACY, INVENTORY...
    @Column(nullable = false, length = 50)
    private String module;

    // View Module, Add Patient, Edit Patient...
    @Column(nullable = false, length = 100)
    private String permissionName;

    // PATIENT_VIEW, PATIENT_ADD...
    @Column(nullable = false, unique = true, length = 100)
    private String permissionCode;

    // Optional navigation link
    @Column(length = 150)
    private String pageLink;

    // Display order inside the module
    private Integer displayOrder = 0;

    // Enable/Disable permission
    private Boolean active = true;
}