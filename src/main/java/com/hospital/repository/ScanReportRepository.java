package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.ScanReport;

public interface ScanReportRepository extends JpaRepository<ScanReport, Long> {

    @Query("""
            SELECT s FROM ScanReport s
            WHERE (:from IS NULL OR s.uploadDate >= :from)
              AND (:to   IS NULL OR s.uploadDate <= :to)
              AND (:scanType IS NULL OR LOWER(COALESCE(s.reportType,'')) = LOWER(:scanType))
            """)
    List<ScanReport> findReportScans(
            @Param("from") String from,
            @Param("to") String to,
            @Param("scanType") String scanType);
}