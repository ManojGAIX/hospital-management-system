package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProcedureMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String procedureName;

    private String department;
    
    private String category;

    private Double charge;

    private String status;
    
}