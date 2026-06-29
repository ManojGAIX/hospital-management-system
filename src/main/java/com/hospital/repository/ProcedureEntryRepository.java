package com.hospital.repository;

import com.hospital.model.ProcedureEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProcedureEntryRepository
        extends JpaRepository<ProcedureEntry, Long> {

    List<ProcedureEntry> findByVisitId(Long visitId);
}