package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.PharmacyPurchaseItem;
import com.hospital.model.PharmacyPurchaseReturnItem;

public interface PharmacyPurchaseReturnItemRepository
        extends JpaRepository<PharmacyPurchaseReturnItem, Long> {

    List<PharmacyPurchaseReturnItem>
    findByPurchaseReturnId(Long purchaseReturnId);

    void deleteByPurchaseReturnId(Long purchaseReturnId);
}