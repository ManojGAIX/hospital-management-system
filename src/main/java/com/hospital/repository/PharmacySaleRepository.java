package com.hospital.repository;

import com.hospital.model.PharmacySale;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PharmacySaleRepository
        extends JpaRepository<PharmacySale, Long> {
	
	List<PharmacySale> findByPatientIdOrderByIdDesc(
	        Long patientId);

    Optional<PharmacySale> findByIdempotencyKey(String idempotencyKey);

    List<PharmacySale> findByInvoiceNumberContainingIgnoreCaseOrPatientNameContainingIgnoreCaseOrMobileContainingIgnoreCase(
            String invoiceNumber,
            String patientName,
            String mobile);

    @Query("""
            SELECT s FROM PharmacySale s
            WHERE (:from IS NULL OR s.saleDate >= :from)
              AND (:to   IS NULL OR s.saleDate <= :to)
            """)
    List<PharmacySale> findReportSales(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to);
}