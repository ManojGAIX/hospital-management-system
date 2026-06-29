package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.PharmacyPurchase;

public interface PharmacyPurchaseRepository
        extends JpaRepository<PharmacyPurchase, Long> {

}