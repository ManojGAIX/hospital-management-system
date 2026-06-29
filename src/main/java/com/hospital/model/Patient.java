package com.hospital.model;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================================
    // BASIC DETAILS
    // =========================================

    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 0, message = "Age must be positive")
    private int age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Pattern(regexp = "\\d{10}", message = "Phone must be 10 digits")
    private String phone;

    // =========================================
    // NEW FIELDS
    // =========================================

    private LocalDate dateOfBirth;
    
    // =========================
    // AUTO GENERATED PRN
    // =========================
    
    @Column(unique = true)
    private String patientCode;

    @Email(message = "Invalid email format")
    private String email;

    @Column(length = 500)
    private String address;

    private String city;

    private String state;

    private String pincode;

    private LocalDateTime registrationDate;

    // =========================================
    // RELATIONSHIP
    // =========================================

    @JsonIgnore
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();

    // =========================================
    // AUTO SET REGISTRATION DATE
    // =========================================

    @PrePersist
    public void prePersist() {

        if (registrationDate == null) {
            registrationDate = LocalDateTime.now();
        }
    }

    // =========================================
    // HELPER METHOD
    // =========================================

    public void addAppointment(Appointment a) {

        a.setPatient(this);

        this.appointments.add(a);
    }
}