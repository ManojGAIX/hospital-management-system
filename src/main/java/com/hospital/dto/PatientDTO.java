package com.hospital.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {

    private Long id;

    private String patientCode;

    // ==========================================
    // BASIC INFORMATION
    // ==========================================

    @NotBlank(message = "Patient Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 120, message = "Age cannot be greater than 120")
    private Integer age;

    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender is required")
    private String gender;

    private String bloodGroup;

    private String maritalStatus;

    private String occupation;

    private String nationality;

    // ==========================================
    // CONTACT INFORMATION
    // ==========================================

    @Pattern(regexp = "\\d{10}", message = "Phone Number must be 10 digits")
    private String phone;

    @Email(message = "Invalid Email Address")
    private String email;

    private String address;

    private String city;

    private String state;

    @Pattern(regexp = "\\d{6}", message = "Pincode must be 6 digits")
    private String pincode;

    // ==========================================
    // EMERGENCY CONTACT
    // ==========================================

    private String emergencyContactName;

    @Pattern(regexp = "\\d{10}", message = "Emergency Contact must be 10 digits")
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

    private Boolean active;

    // ==========================================
    // AUDIT INFORMATION
    // ==========================================

    private LocalDateTime registrationDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;
}