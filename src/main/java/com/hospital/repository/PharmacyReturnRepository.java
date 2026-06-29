package com.hospital.repository;

import com.hospital.model.PharmacyReturn;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacyReturnRepository
        extends JpaRepository<PharmacyReturn, Long> {
}	