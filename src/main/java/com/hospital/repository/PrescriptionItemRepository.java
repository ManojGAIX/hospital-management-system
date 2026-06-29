package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.model.PrescriptionItem;

public interface PrescriptionItemRepository
        extends JpaRepository<PrescriptionItem, Long> {

}