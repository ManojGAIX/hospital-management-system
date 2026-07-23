package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrEmployeeDocument;

public interface HrEmployeeDocumentRepository extends JpaRepository<HrEmployeeDocument, Long> {}
