package com.hospital.service;

import com.hospital.dto.PharmacyBillDTO;
import com.hospital.enums.PaymentMode;
import com.hospital.model.Medicine;
import com.hospital.model.PharmacySale;
import com.hospital.model.PharmacySaleItem;
import com.hospital.repository.MedicineRepository;
import com.hospital.repository.PharmacySaleItemRepository;
import com.hospital.repository.PharmacySaleRepository;
import com.hospital.repository.PrescriptionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import com.hospital.dto.PharmacySaleReportDTO;
import org.springframework.data.domain.Sort;

@Service
public class PharmacyBillingService {

	@Autowired
	private PharmacySaleRepository saleRepo;

	@Autowired
	private PharmacySaleItemRepository itemRepo;

	@Autowired
	private MedicineRepository medicineRepo;

	@Autowired
	private PrescriptionRepository prescriptionRepo;

	public PharmacySale saveBill(PharmacyBillDTO dto) {

		PharmacySale sale = new PharmacySale();

		// ==========================================
		// GENERATE INVOICE NUMBER
		// ==========================================

		long count = saleRepo.count() + 1;

		String invoiceNumber = "INV-PH-" + LocalDate.now().getYear() + "-" + String.format("%05d", count);

		sale.setInvoiceNumber(invoiceNumber);

		sale.setPatientId(dto.getPatientId());

		sale.setPatientName(dto.getPatientName());

		sale.setMobile(dto.getMobile());

		sale.setSubtotal(dto.getSubtotal());

		sale.setDiscount(dto.getDiscount());

		sale.setGstAmount(dto.getGstAmount());

		sale.setFinalAmount(dto.getFinalAmount());

		sale.setSaleDate(LocalDateTime.now());

		if (dto.getVisitId() != null) {
			prescriptionRepo.markAsBilled(dto.getVisitId());
		}
		
		sale.setPaymentMode(
		        PaymentMode.valueOf(
		                dto.getPaymentMode()));

		sale.setCashAmount(dto.getCashAmount());
		sale.setUpiAmount(dto.getUpiAmount());
		sale.setCardAmount(dto.getCardAmount());

		PharmacySale savedSale = saleRepo.save(sale);

		// =====================================
		// SAVE ITEMS + STOCK DEDUCTION
		// =====================================

		for (PharmacyBillDTO.Item i : dto.getItems()) {

			PharmacySaleItem item = new PharmacySaleItem();

			item.setSaleId(savedSale.getId());

			item.setMedicineId(i.getMedicineId());

			item.setMedicineName(i.getMedicineName());

			item.setQuantity(i.getQuantity());

			item.setUnitPrice(i.getUnitPrice());

			item.setGstPercent(i.getGstPercent());

			item.setSubtotal(i.getSubtotal());

			itemRepo.save(item);

			// STOCK UPDATE

			Medicine medicine = medicineRepo.findById(i.getMedicineId()).orElseThrow();

			int currentStock = medicine.getStockQuantity();

			if (currentStock < i.getQuantity()) {

				throw new RuntimeException("Insufficient stock for " + medicine.getMedicineName());
			}

			medicine.setStockQuantity(currentStock - i.getQuantity());

		//	medicineRepo.save(medicine);
			
			medicineRepo.saveAndFlush(medicine);
		}

		return savedSale;
	}

	public List<PharmacySaleReportDTO> getSalesReport() {
		List<PharmacySale> sales = saleRepo.findAll(Sort.by(Sort.Direction.DESC, "id"));
		List<PharmacySaleReportDTO> report = new ArrayList<>();
		for (PharmacySale sale : sales) {
			List<PharmacySaleItem> items = itemRepo.findBySaleId(sale.getId());
			for (PharmacySaleItem item : items) {
				PharmacySaleReportDTO dto = new PharmacySaleReportDTO();
				dto.setInvoiceNumber(sale.getInvoiceNumber());
				dto.setPatientId(sale.getPatientId());
				dto.setPatientName(sale.getPatientName());
				dto.setMobile(sale.getMobile());
				dto.setSaleDate(sale.getSaleDate());
				dto.setMedicineName(item.getMedicineName());
				dto.setQuantity(item.getQuantity());
				dto.setUnitPrice(item.getUnitPrice());
				dto.setSubtotal(item.getSubtotal());
				dto.setBatchNo(item.getBatchNo());
				dto.setExpiryDate(item.getExpiryDate());
				report.add(dto);
			}
		}
		return report;
	}
}