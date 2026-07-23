package com.hospital.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "discharge_summaries")
@Data
public class DischargeSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Patient Information
    private Long patientId;
    private String patientName;
    private String ageSex;
    private String prnIpNo;
    private String address;
    private String consultant;
    private LocalDate dateOfAdmission;
    private LocalDate dateOfDischarge;

    // Final Diagnosis
    @Column(columnDefinition = "TEXT")
    private String finalDiagnosis;

    // Procedure / Surgery Performed
    @Column(columnDefinition = "TEXT")
    private String procedurePerformed;

    // Presenting Complaints
    @Column(columnDefinition = "TEXT")
    private String presentingComplaints;

    // History of Present Illness
    @Column(columnDefinition = "TEXT")
    private String historyPresentIllness;

    // Examination Findings - General Examination
    private String pulse;
    private String bloodPressure;
    private String temperature;
    private String respiratoryRate;
    private String spo2;

    // Local/Systemic Examination
    @Column(columnDefinition = "TEXT")
    private String localSystemicExam;

    // Past History
    private String diabetesMellitus;
    private String hypertension;
    @Column(columnDefinition = "TEXT")
    private String previousSurgery;
    @Column(columnDefinition = "TEXT")
    private String drugAllergy;
    @Column(columnDefinition = "TEXT")
    private String otherSignificantHistory;

    // Investigations
    @Column(columnDefinition = "TEXT")
    private String investigationCbc;
    @Column(columnDefinition = "TEXT")
    private String investigationEsr;
    @Column(columnDefinition = "TEXT")
    private String investigationCrp;
    @Column(columnDefinition = "TEXT")
    private String investigationRft;
    @Column(columnDefinition = "TEXT")
    private String investigationLft;
    @Column(columnDefinition = "TEXT")
    private String investigationBloodSugar;
    @Column(columnDefinition = "TEXT")
    private String investigationImaging; // X-ray / CT / MRI / Ultrasound
    @Column(columnDefinition = "TEXT")
    private String investigationOther;

    // Hospital Course / Treatment Given
    @Column(columnDefinition = "TEXT")
    private String hospitalCourse;

    // Medications Given During Hospital Stay
    @Column(columnDefinition = "TEXT")
    private String medicationsDuringStay;

    // Condition at Discharge
    private boolean consciousAndOriented;
    private boolean afebrile;
    private boolean hemodynamicallyStable;
    private boolean woundHealthy;
    private boolean ambulatingAsTolerated;

    // Discharge Medications
    @Column(columnDefinition = "TEXT")
    private String dischargeMedications;

    // Discharge Advice
    @Column(columnDefinition = "TEXT")
    private String dischargeAdvice;

    // Follow-up
    private String followUp;
}
