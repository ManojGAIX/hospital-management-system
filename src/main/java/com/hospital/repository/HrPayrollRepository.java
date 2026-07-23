package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrPayroll;

public interface HrPayrollRepository extends JpaRepository<HrPayroll, Long> {}
