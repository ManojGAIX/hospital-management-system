package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospital.model.LabResult;
import com.hospital.model.LabTest;

@Repository
public interface LabTestRepository extends JpaRepository<LabTest, Long> {
    // This fetches the actual list of tests for the table
	List<LabTest> findByPatientIdAndBilledFalse(Long patientId);
    
    @Query("SELECT SUM(lt.amount) FROM LabTest lt WHERE lt.patientId = :patientId")
    Double sumFeesByPatientId(@Param("patientId") Long patientId);
    
    List<LabTest> findByVisitIdAndBilledFalse(
            Long visitId
    );
    
    List<LabTest> findByPatientIdOrderByIdDesc(
            Long patientId);
}
