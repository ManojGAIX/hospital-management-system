package com.hospital.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "hr_employees")
@Data
public class HrEmployee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private String name;
    private String mobile;
    private String email;
    private String department;
    private String designation;
    private String type;
    private LocalDate joiningDate;
    private String manager;
    private String status;
    private String emergency;
    private String bank;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hr_employee_document_names", joinColumns = @JoinColumn(name = "employee_id"))
    @Column(name = "document_name")
    private List<String> documents = new ArrayList<>();
}



