package com.hospital.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "hr_payroll")
@Data
public class HrPayroll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;
    private BigDecimal basic;
    private BigDecimal hra;
    private BigDecimal da;
    private BigDecimal allowance;
    private BigDecimal deductions;
    private BigDecimal netSalary;
    private String status;
}
