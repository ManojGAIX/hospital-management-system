package com.hospital.repository;

import com.hospital.model.SupplierMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierMasterRepository
        extends JpaRepository<SupplierMaster, Long> {

    List<SupplierMaster> findBySupplierNameContainingIgnoreCase(
            String supplierName
    );
}