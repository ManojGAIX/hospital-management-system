package com.hospital.repository;

import com.hospital.model.PharmacyReturn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PharmacyReturnRepository
        extends JpaRepository<PharmacyReturn, Long> {

    List<PharmacyReturn> findBySaleItemId(Long saleItemId);
}	