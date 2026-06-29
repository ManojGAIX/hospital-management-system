package com.hospital.repository;

import com.hospital.model.LabParameterMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabParameterMasterRepository
        extends JpaRepository<LabParameterMaster, Long> {

    List<LabParameterMaster> findByTestName(String testName);
}