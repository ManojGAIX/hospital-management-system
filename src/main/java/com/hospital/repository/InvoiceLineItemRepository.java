package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Invoice;
import com.hospital.model.InvoiceLineItem;

public interface InvoiceLineItemRepository extends JpaRepository<InvoiceLineItem, Long> {
	
	List<InvoiceLineItem> findByInvoiceId(Long invoiceId);

}
