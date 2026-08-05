package com.hospital.model;

import com.hospital.common.BaseEntity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "supplier_master")
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierMaster extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String supplierCode;

    private String supplierName;

    private String contactPerson;

    private String mobile;

    private String email;

    private String gstNumber;

    private String drugLicenseNo;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String status = "ACTIVE";
}