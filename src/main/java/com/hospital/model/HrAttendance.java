package com.hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.hospital.common.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "hr_attendance")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrAttendance extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private String employeeId;
    private String employeeName;
    private String department;
    private LocalDate attendanceDate;
    private LocalTime inTime;
    private LocalTime outTime;
    private String totalHours;
    private String overtime;
    private String status;
}
