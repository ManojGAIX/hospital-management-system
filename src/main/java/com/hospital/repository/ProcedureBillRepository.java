package com.hospital.repository;

import com.hospital.dto.ProcedureBillDTO;
import com.hospital.model.ProcedureBill;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcedureBillRepository
        extends JpaRepository<ProcedureBill, Long> {
	
	ProcedureBill findByBillNo(String billNo);
	
	List<ProcedureBill> findByPatientIdOrderByIdDesc(
	        Long patientId);

}