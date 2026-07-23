package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.model.DischargeSummary;
import java.util.List;

public interface DischargeSummaryRepository extends JpaRepository<DischargeSummary, Long> {
    List<DischargeSummary> findByPatientId(Long patientId);
}
