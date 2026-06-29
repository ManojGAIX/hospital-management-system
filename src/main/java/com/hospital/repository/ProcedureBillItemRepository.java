package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.dto.PharmacyBillDTO.Item;
import com.hospital.model.ProcedureBillItem;

public interface ProcedureBillItemRepository
        extends JpaRepository<ProcedureBillItem, Long> {
	
	List<ProcedureBillItem> findByBillId(Long billId);
	
}