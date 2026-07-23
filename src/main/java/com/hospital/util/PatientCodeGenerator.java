package com.hospital.util;

import java.time.LocalDate;

public final class PatientCodeGenerator {

    private PatientCodeGenerator() {
        // Prevent instantiation
    }

    /**
     * Generates Patient Code
     *
     * Example:
     * PRN000001
     * PRN000125
     */
    public static String generate(Long patientId) {

        if (patientId == null) {
            throw new IllegalArgumentException("Patient ID cannot be null.");
        }

        return "PRN" + String.format("%06d", patientId);
    }

    /**
     * Future Ready Format
     *
     * Example:
     * MOH250700001
     *
     * Uncomment this method if required later.
     */
    /*
    public static String generateHospitalCode(Long patientId) {

        LocalDate today = LocalDate.now();

        String year = String.valueOf(today.getYear()).substring(2);

        String month = String.format("%02d", today.getMonthValue());

        return "MOH"
                + year
                + month
                + String.format("%05d", patientId);
    }
    */
}