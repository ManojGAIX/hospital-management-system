package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrAttendance;

public interface HrAttendanceRepository extends JpaRepository<HrAttendance, Long> {}
