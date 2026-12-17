package com.hospital.repository;

import com.hospital.dto.ProcedureBillDTO;
import com.hospital.model.ProcedureBill;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProcedureBillRepository
        extends JpaRepository<ProcedureBill, Long> {
	
	ProcedureBill findByBillNo(String billNo);
	
	List<ProcedureBill> findByPatientIdOrderByIdDesc(
	        Long patientId);

	@Query("""
	        SELECT b FROM ProcedureBill b
	        WHERE (:from IS NULL OR b.billDate >= :from)
	          AND (:to   IS NULL OR b.billDate <= :to)
	        """)
	List<ProcedureBill> findReportProcedureBills(
	        @Param("from") LocalDateTime from,
	        @Param("to") LocalDateTime to);
}