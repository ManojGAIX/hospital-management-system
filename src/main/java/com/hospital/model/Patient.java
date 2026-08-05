package com.hospital.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospital.common.BaseEntity;
import com.hospital.util.PatientCodeGenerator;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Patient extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==========================================
    // PATIENT IDENTIFICATION
    // ==========================================

    @Column(unique = true)
    private String patientCode;

    // ==========================================
    // BASIC INFORMATION
    // ==========================================

    @NotBlank(message = "Patient Name is required")
    @Size(max = 100)
    private String name;

    @Min(value = 0)
    @Max(value = 120)
    private Integer age;

    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender is required")
    private String gender;

    private String bloodGroup;

    private String maritalStatus;

    private String occupation;

    private String nationality = "Indian";
    
    // ==========================================
    // CONTACT INFORMATION
    // ==========================================

    @Pattern(regexp = "\\d{10}", message = "Invalid Phone Number")
    @Column(unique = true)
    private String phone;

    @Email
    private String email;

    @Column(length = 500)
    private String address;

    private String city;

    private String state;

    @Pattern(regexp = "\\d{6}")
    private String pincode;

    // ==========================================
    // EMERGENCY CONTACT
    // ==========================================

    private String emergencyContactName;

    @Pattern(regexp = "\\d{10}")
    private String emergencyContactNumber;

    // ==========================================
    // MEDICAL INFORMATION
    // ==========================================

    private String allergies;

    private String chronicDiseases;

    private String remarks;

    // ==========================================
    // STATUS
    // ==========================================

    private Boolean active = true;
    
    // ==========================================
    // AUDIT INFORMATION
    // ==========================================

    private LocalDateTime registrationDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;

    // ==========================================
    // RELATIONSHIPS
    // ==========================================

    @JsonIgnore
    @OneToMany(
        mappedBy = "patient",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<Appointment> appointments = new ArrayList<>();

    // ==========================================
    // ENTITY LIFECYCLE
    // ==========================================

    @PrePersist
    public void prePersist() {

        LocalDateTime now = LocalDateTime.now();

        if (registrationDate == null) {
            registrationDate = now;
        }

        createdAt = now;
        updatedAt = now;

        if (active == null) {
            active = true;
        }
    }

    @PreUpdate
    public void preUpdate() {

        updatedAt = LocalDateTime.now();
    }

    // ==========================================
    // HELPER METHODS
    // ==========================================

    public void addAppointment(Appointment appointment) {

        appointment.setPatient(this);

        appointments.add(appointment);
    }

    public void removeAppointment(Appointment appointment) {

        appointments.remove(appointment);

        appointment.setPatient(null);
    }
    
    @PostPersist
    public void generatePatientCode() {
        if (patientCode == null) {
            patientCode = PatientCodeGenerator.generate(id);
        }
    }
}