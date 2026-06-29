package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.model.PharmacyPurchaseItem;

public interface PharmacyPurchaseItemRepository
        extends JpaRepository<PharmacyPurchaseItem, Long> {

    List<PharmacyPurchaseItem> findByPurchaseId(Long purchaseId);
    
    @Query("""
    		SELECT p
    		FROM PharmacyPurchaseItem p
    		""")
    		List<PharmacyPurchaseItem> getAllStockItems();
  
}