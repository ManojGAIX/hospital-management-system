package com.hospital.repository;

import com.hospital.model.Invoice;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
	
	List<Invoice> findByPatientIdOrderByIdDesc(
	        Long patientId);

	Optional<Invoice> findByIdempotencyKey(String idempotencyKey);

	Optional<Invoice> findFirstByVisitIdOrderByIdDesc(Long visitId);

	@Query("""
	        SELECT i FROM Invoice i
	        WHERE (:from IS NULL OR i.invoiceDate >= :from)
	          AND (:to   IS NULL OR i.invoiceDate <= :to)
	        """)
	List<Invoice> findReportInvoices(
	        @Param("from") LocalDateTime from,
	        @Param("to") LocalDateTime to);
}
