package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.BedAssignment;

public interface BedAssignmentRepository extends JpaRepository<BedAssignment, Long>{
	
	 @Query("SELECT ba.patientName, b.bedNumber, b.roomType, ba.admissionDate, b.pricePerDay " +
	           "FROM BedAssignment ba JOIN Bed b ON ba.bedId = b.id " +
	           "WHERE ba.bedId = :bedId AND ba.dischargeDate IS NULL")
	    Object getActiveDischargeDetails(@Param("bedId") Long bedId);

	// Spring Data JPA derives the query: 
    // SELECT * FROM bed_assignment WHERE bed_id = ? AND discharge_date IS NULL
    BedAssignment findByBedIdAndDischargeDateIsNull(Long bedId);
    
    // Find the assignment where dischargeDate is null (patient is still in bed)
    BedAssignment findByPatientIdAndDischargeDateIsNull(Long patientId);
    
    BedAssignment findByVisitIdAndDischargeDateIsNull(
            Long visitId
    );
    
    BedAssignment findTopByBedIdOrderByIdDesc(Long bedId);
    
    List<BedAssignment> findByPatientIdOrderByIdDesc(
            Long patientId);

    List<BedAssignment> findByDischargeDateIsNotNullOrderByIdDesc();
    

}
