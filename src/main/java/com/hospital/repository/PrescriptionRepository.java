package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospital.model.Prescription;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPatientId(Long patientId);

    List<Prescription> findByPatientIdAndBilledFalse(Long patientId);

    List<Prescription> findByVisitIdAndBilledFalse(Long visitId);

    List<Prescription> findByVisitId(Long visitId);

    List<Prescription> findByPatientIdOrderByIdDesc(Long patientId);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Prescription p
        SET p.billed = true
        WHERE p.visitId = :visitId
    """)
    void markAsBilled(
            @Param("visitId") Long visitId
    );
}