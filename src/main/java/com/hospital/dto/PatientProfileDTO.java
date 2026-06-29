package com.hospital.dto;

import java.util.List;

import com.hospital.model.Appointment;
import com.hospital.model.BedAssignment;
import com.hospital.model.Invoice;
import com.hospital.model.LabTest;
import com.hospital.model.Patient;
import com.hospital.model.PatientVisit;
import com.hospital.model.PharmacySale;
import com.hospital.model.PhysioSession;
import com.hospital.model.Prescription;
import com.hospital.model.ProcedureBill;

import lombok.Data;

@Data
public class PatientProfileDTO {

    private Patient patient;

    private List<PatientVisit> visits;

    private List<Appointment> appointments;

    private List<Prescription> prescriptions;

    private List<LabTest> labTests;

    private List<PharmacySale> pharmacySales;

    private List<ProcedureBillDTO> procedureBills;

    private List<Invoice> invoices;

    private List<PhysioSession> physioSessions;

    private List<BedAssignment> bedAssignments;

    private Long visitCount;

    private Long prescriptionCount;

    private Long labCount;

    private Long pharmacyCount;

    private Long procedureCount;

    private Long invoiceCount;

    private Long physioCount;

    private Long admissionCount;

    private Double totalRevenue;
}