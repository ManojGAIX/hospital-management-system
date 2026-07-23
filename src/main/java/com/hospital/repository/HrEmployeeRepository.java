package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrEmployee;

public interface HrEmployeeRepository extends JpaRepository<HrEmployee, Long> {}
