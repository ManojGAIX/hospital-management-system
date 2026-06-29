package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.PatientVisit;

import jakarta.transaction.Transactional;

public interface PatientVisitRepository extends JpaRepository<PatientVisit, Long> {

	// In PatientVisitRepository.java
	Optional<PatientVisit> findTopByPatientIdOrderByIdDesc(Long patientId);
	PatientVisit findLatestByPatientId(Long patientId);
    
    List<PatientVisit> findByPatientIdAndStatusOrderByIdDesc(
            Long patientId,
            String status
    );
    
    @Modifying
    @Transactional
    @Query("UPDATE PatientVisit p SET p.status='CLOSED' " +
           "WHERE p.patientId=:patientId AND UPPER(p.status)='ACTIVE'")
    void closeActiveVisits(@Param("patientId") Long patientId);
    
    List<PatientVisit> findByPatientIdOrderByIdDesc(
            Long patientId);
}
