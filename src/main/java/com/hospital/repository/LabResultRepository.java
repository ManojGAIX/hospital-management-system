package com.hospital.repository;

import com.hospital.model.LabParameterMaster;
import com.hospital.model.LabResult;
import com.hospital.model.LabResultDetail;	

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabResultRepository
        extends JpaRepository<LabResult, Long> {

    List<LabResult> findByLabTestId(Long labTestId);
}