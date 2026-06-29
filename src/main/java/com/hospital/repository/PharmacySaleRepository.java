package com.hospital.repository;

import com.hospital.model.PharmacySale;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacySaleRepository
        extends JpaRepository<PharmacySale, Long> {
	
	List<PharmacySale> findByPatientIdOrderByIdDesc(
	        Long patientId);
}