package com.hospital.repository;

import com.hospital.model.LabResultDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabResultDetailRepository
        extends JpaRepository<LabResultDetail, Long> {

    List<LabResultDetail> findByLabTestId(Long labTestId);
}