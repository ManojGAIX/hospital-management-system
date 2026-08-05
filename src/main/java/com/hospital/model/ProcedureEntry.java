package com.hospital.model;

import java.time.LocalDateTime;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcedureEntry extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private Long visitId;

    private String patientName;

    private String mobile;

    private Long procedureId;

    private String procedureName;

    private Integer quantity;

    private Double unitPrice;

    private Double amount;

    private String remarks;

    private LocalDateTime entryDate;
}