package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.ScanReport;

public interface ScanReportRepository extends JpaRepository<ScanReport, Long> {
	
}