package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "lab_results")
@Data
@EqualsAndHashCode(callSuper = true)
public class LabResult extends BaseEntity{

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long labTestId;

    private String parameterName;

    private String resultValue;

    private String normalRange;

    private String unit;
}