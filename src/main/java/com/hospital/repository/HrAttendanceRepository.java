package com.hospital.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrAttendance;

public interface HrAttendanceRepository extends JpaRepository<HrAttendance, Long> {
    Optional<HrAttendance> findFirstByEmployeeIdAndAttendanceDate(String employeeId, LocalDate attendanceDate);
}
