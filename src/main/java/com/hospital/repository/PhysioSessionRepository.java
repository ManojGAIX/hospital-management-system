package com.hospital.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.PhysioSession;
import com.hospital.model.SystemConfig;

public interface PhysioSessionRepository extends JpaRepository<PhysioSession, Long> {

    List<PhysioSession> findByPatientNameContainingIgnoreCase(String patientName);

    List<PhysioSession> findByStatus(String status);
    
    long countByStatus(String status);

    @Query("""
            SELECT COUNT(p)
            FROM PhysioSession p
            WHERE p.sessionDate = :today
           """)
    long countTodaySessions(@Param("today") LocalDate today);

    @Query("""
            SELECT COALESCE(SUM(p.sessionFees),0)
            FROM PhysioSession p
           """)
    Double getTotalRevenue();
    
    List<PhysioSession> findByVisitIdAndBilledFalse(Long visitId);
    
    List<PhysioSession> findByPatientIdOrderByIdDesc(
            Long patientId);

}
