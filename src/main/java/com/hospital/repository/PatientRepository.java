package com.hospital.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // ==========================================
    // ACTIVE PATIENTS
    // ==========================================

    List<Patient> findByActiveTrue();

    Optional<Patient> findByIdAndActiveTrue(Long id);

    // ==========================================
    // PATIENT CODE
    // ==========================================

    Optional<Patient> findByPatientCode(String patientCode);

    boolean existsByPatientCode(String patientCode);

    // ==========================================
    // PHONE
    // ==========================================

    Optional<Patient> findByPhone(String phone);

    List<Patient> findByPhoneAndActiveTrue(String phone);

    boolean existsByPhone(String phone);

    // ==========================================
    // SEARCH
    // ==========================================

    @Query("""
            SELECT p
            FROM Patient p
            WHERE p.active = true
            AND (
                LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR p.phone LIKE CONCAT('%', :keyword, '%')
                OR LOWER(p.patientCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            ORDER BY p.registrationDate DESC
            """)
    List<Patient> searchPatients(@Param("keyword") String keyword);

    // ==========================================
    // DASHBOARD
    // ==========================================

    long countByActiveTrue();

    long countByGenderIgnoreCaseAndActiveTrue(String gender);

    long countByRegistrationDateBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    List<Patient> findByRegistrationDateBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}