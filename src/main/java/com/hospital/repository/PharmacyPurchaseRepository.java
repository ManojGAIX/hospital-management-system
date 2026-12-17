package com.hospital.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.PharmacyPurchase;
import jakarta.persistence.LockModeType;

public interface PharmacyPurchaseRepository
        extends JpaRepository<PharmacyPurchase, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM PharmacyPurchase p WHERE p.id = :purchaseId")
    Optional<PharmacyPurchase> findByIdForUpdate(@Param("purchaseId") Long purchaseId);
}