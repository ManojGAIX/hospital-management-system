package com.hospital.config;

import java.util.List;

public class DefaultPrivileges {

    public static final List<DefaultPrivilege> PRIVILEGES = List.of(

    		// ===============================
    		// DASHBOARD
    		// ===============================

    		new DefaultPrivilege("DASHBOARD", "Dashboard", "DASHBOARD_VIEW", "/dashboard", 1),
    		
    		
    		// ===============================
    		// PATIENT
    		// ===============================

    		new DefaultPrivilege("PATIENT", "Patient Module", "PATIENT_VIEW", null, 1),

    		new DefaultPrivilege("PATIENT", "Registration", "PATIENT_REGISTRATION", "/patients", 2),

    		new DefaultPrivilege("PATIENT", "Appointments", "PATIENT_APPOINTMENTS", "/appointments", 3),

    		new DefaultPrivilege("PATIENT", "Patient Profile", "PATIENT_PROFILE", "/PatientProfile", 4),
    		

    		// ===============================
    		// DOCTOR
    		// ===============================

    		new DefaultPrivilege("DOCTOR", "Doctor Module", "DOCTOR_VIEW", "DOCTOR", 1),

    		new DefaultPrivilege("DOCTOR", "Prescriptions", "DOCTOR_PRESCRIPTIONS", "/prescriptions", 2),
    		
    		
    		
    		// ===============================
    		// BILLING
    		// ===============================

    		new DefaultPrivilege("BILLING", "Billing Module", "BILLING_VIEW", "BILLING", 1),

    		new DefaultPrivilege("BILLING", "Invoice Billing", "BILLING_INVOICE", "/billing", 2),

    		new DefaultPrivilege("BILLING", "Invoice History", "BILLING_HISTORY", "/invoice-history", 3),
    		
    		
    		// ===============================
    		// PROCEDURE
    		// ===============================

    		new DefaultPrivilege("PROCEDURE", "Procedure Module", "PROCEDURE_VIEW", null, 1),

    		new DefaultPrivilege("PROCEDURE", "Procedure Master", "PROCEDURE_MASTER", "/procedure-master", 2),

    		new DefaultPrivilege("PROCEDURE", "Procedure Billing", "PROCEDURE_BILLING", "/procedure-billing", 3),

    		new DefaultPrivilege("PROCEDURE", "Procedure History", "PROCEDURE_HISTORY", "/procedure-history", 4),
    		
    		
    		// ===============================
    		// LABORATORY
    		// ===============================

    		new DefaultPrivilege("LABORATORY", "Laboratory Module", "LAB_VIEW", null, 1),

    		new DefaultPrivilege("LABORATORY", "Lab Tests", "LAB_TESTS", "/labtests", 2),

    		new DefaultPrivilege("LABORATORY", "Lab Result Entry", "LAB_RESULT_ENTRY", "/LabResultEntry", 3),

    		new DefaultPrivilege("LABORATORY", "Lab Reports", "LAB_REPORTS", "/scanreports", 4),
    		
    		
    		
    		// ===============================
    		// PHARMACY
    		// ===============================

    		new DefaultPrivilege("PHARMACY", "Pharmacy Module", "PHARMACY_VIEW", null, 1),

    		new DefaultPrivilege("PHARMACY", "Pharmacy Billing", "PHARMACY_BILLING", "/PharmacyBilling", 2),

    		new DefaultPrivilege("PHARMACY", "AI Pharmacy Intelligence", "AI_PHARMACY", "/ai-pharmacy", 3),

    		new DefaultPrivilege("PHARMACY", "Pharmacy Billing History", "PHARMACY_HISTORY", "/PharmacyHistory", 4),
    		
    		
    		
    		// ===============================
    		// INVENTORY
    		// ===============================

    		new DefaultPrivilege("INVENTORY", "Inventory Module", "INVENTORY_VIEW", null, 1),

    		new DefaultPrivilege("INVENTORY", "Medicine Master", "MEDICINE_MASTER", "/medicines", 2),

    		new DefaultPrivilege("INVENTORY", "Supplier Master", "SUPPLIER_MASTER", "/SupplierMaster", 3),

    		new DefaultPrivilege("INVENTORY", "Purchase (GRN)", "PURCHASE_GRN", "/PharmacyPurchase", 4),

    		new DefaultPrivilege("INVENTORY", "Purchase Register", "PURCHASE_REGISTER", "/PurchaseRegister", 5),

    		new DefaultPrivilege("INVENTORY", "Current Stock Register", "CURRENT_STOCK_REGISTER", "/CurrentStockRegister", 6),

    		new DefaultPrivilege("INVENTORY", "Purchase Return", "PURCHASE_RETURN", "/PurchaseReturn", 7),
    		
    		
    		
    		// ===============================
    		// INPATIENT (IPD)
    		// ===============================

    		new DefaultPrivilege("INPATIENT", "Inpatient Module", "IPD_VIEW", null, 1),

    		new DefaultPrivilege("INPATIENT", "Beds & Wards", "BEDS_WARDS", "/beds", 2),

    		new DefaultPrivilege("INPATIENT", "Discharge Summary", "DISCHARGE_SUMMARY", "/discharge-summary", 3),
    		
    		
    		// ===============================
    		// PHYSIOTHERAPY
    		// ===============================

    		new DefaultPrivilege("PHYSIOTHERAPY", "Physiotherapy Module", "PHYSIO_VIEW", "/physio", 1),
    		
    		
    		
    		// ===============================
    		// STAFF
    		// ===============================

    		new DefaultPrivilege("STAFF", "Staff Module", "STAFF_VIEW", "/doctors", 1),
    		
    		
    		// ===============================
    		// USER & ROLES
    		// ===============================

    		new DefaultPrivilege("USER_MASTER", "User & Roles Module", "USER_MASTER_VIEW", "/userMaster", 1),
    		
    		
    		// ===============================
    		// SETTINGS
    		// ===============================

    		new DefaultPrivilege("SETTINGS", "Settings Module", "SETTINGS_VIEW", "/settings", 1),

    		// ===============================
    		// OPD MANAGEMENT
    		// ===============================

    		new DefaultPrivilege("OPD_MANAGEMENT", "OPD Management Module", "OPD_VIEW", null, 1),

    		new DefaultPrivilege("OPD_MANAGEMENT", "OPD Dashboard", "OPD_DASHBOARD", "/opd/dashboard", 2),

    		new DefaultPrivilege("OPD_MANAGEMENT", "Queue Management", "OPD_QUEUE_MANAGEMENT", "/opd/queue", 3),

		new DefaultPrivilege("OPD_MANAGEMENT", "Vitals & Triage", "OPD_VITALS_TRIAGE", "/opd/vitals-triage", 4),

    		new DefaultPrivilege("OPD_MANAGEMENT", "Doctor Queue", "OPD_DOCTOR_QUEUE", "/opd/doctor-queue", 5),

    		new DefaultPrivilege("OPD_MANAGEMENT", "Live Token Display", "OPD_TV_DISPLAY", "/opd/tv-display", 6),

    		new DefaultPrivilege("OPD_MANAGEMENT", "Queue History", "OPD_QUEUE_HISTORY", "/opd/history", 7)
    		
    		
    		
    );

}