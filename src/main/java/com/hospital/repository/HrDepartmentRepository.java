package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrDepartment;

public interface HrDepartmentRepository extends JpaRepository<HrDepartment, Long> {}
