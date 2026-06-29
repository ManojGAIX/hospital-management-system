package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.model.ProcedureMaster;

public interface ProcedureMasterRepository
        extends JpaRepository<ProcedureMaster, Long> {
}