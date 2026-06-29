package com.hospital.repository;

import com.hospital.model.Invoice;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
	
	List<Invoice> findByPatientIdOrderByIdDesc(
	        Long patientId);
}
