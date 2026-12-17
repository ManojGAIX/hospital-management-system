package com.hospital.repository;

import com.hospital.model.PharmacySaleItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface PharmacySaleItemRepository
        extends JpaRepository<PharmacySaleItem, Long> {

    List<PharmacySaleItem> findBySaleId(Long saleId);

    List<PharmacySaleItem> findBySaleIdIn(Collection<Long> saleIds);
}