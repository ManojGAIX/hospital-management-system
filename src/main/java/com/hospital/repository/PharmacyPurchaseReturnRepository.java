package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.model.PharmacyPurchaseReturn;

public interface PharmacyPurchaseReturnRepository
        extends JpaRepository<PharmacyPurchaseReturn, Long> {
}