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
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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

	@Transactional
	public PharmacySale saveBill(PharmacyBillDTO dto) {
		if (dto == null || dto.getItems() == null || dto.getItems().isEmpty()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one medicine is required");
		}

		if (dto.getIdempotencyKey() != null && !dto.getIdempotencyKey().trim().isEmpty()) {
			Optional<PharmacySale> existing = saleRepo.findByIdempotencyKey(dto.getIdempotencyKey().trim());
			if (existing.isPresent()) {
				return existing.get();
			}
		}

		PharmacySale sale = new PharmacySale();
		sale.setIdempotencyKey(
				dto.getIdempotencyKey() == null ? null : dto.getIdempotencyKey().trim());

		// ==========================================
		// GENERATE INVOICE NUMBER
		// ==========================================

		long count = saleRepo.count() + 1;

		String invoiceNumber = "INV-PH-" + LocalDate.now().getYear() + "-" + String.format("%05d", count);

		sale.setInvoiceNumber(invoiceNumber);

		sale.setPatientId(dto.getPatientId());

		sale.setPatientName(dto.getPatientName());

		sale.setMobile(dto.getMobile());

		PaymentMode mode;
		try {
			mode = PaymentMode.valueOf(dto.getPaymentMode());
		} catch (RuntimeException exception) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid payment mode", exception);
		}
		boolean isCredit = mode == PaymentMode.CREDIT;

		if (isCredit) {
			sale.setSubtotal(0.0);
			sale.setDiscount(0.0);
			sale.setGstAmount(0.0);
			sale.setFinalAmount(0.0);
			sale.setCashAmount(0.0);
			sale.setUpiAmount(0.0);
			sale.setCardAmount(0.0);
			sale.setIssueCategory(dto.getIssueCategory());
			sale.setCreditPersonName(dto.getCreditPersonName());
			sale.setCreditRemarks(dto.getCreditRemarks());
		} else {
			sale.setSubtotal(dto.getSubtotal());
			sale.setDiscount(dto.getDiscount());
			sale.setGstAmount(dto.getGstAmount());
			sale.setFinalAmount(dto.getFinalAmount());
			sale.setCashAmount(dto.getCashAmount());
			sale.setUpiAmount(dto.getUpiAmount());
			sale.setCardAmount(dto.getCardAmount());
			sale.setIssueCategory(null);
			sale.setCreditPersonName(null);
			sale.setCreditRemarks(null);
		}

		sale.setSaleDate(LocalDateTime.now());

		if (dto.getVisitId() != null) {
			prescriptionRepo.markAsBilled(dto.getVisitId());
		}

		sale.setPaymentMode(mode);

		PharmacySale savedSale = saleRepo.save(sale);

		// =====================================
		// SAVE ITEMS + STOCK DEDUCTION
		// =====================================

		for (PharmacyBillDTO.Item i : dto.getItems()) {
			if (i == null || i.getMedicineId() == null || i.getQuantity() == null || i.getQuantity() <= 0) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Each bill item needs a medicine and positive quantity");
			}

			Medicine medicine = medicineRepo.findByIdForUpdate(i.getMedicineId())
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medicine not found"));
			if (!medicine.hasActiveStatus()) {
				throw new ResponseStatusException(HttpStatus.CONFLICT, "Medicine is inactive: " + medicine.getMedicineName());
			}
			if (medicine.getExpiryDate() != null && !medicine.getExpiryDate().isAfter(LocalDate.now())) {
				throw new ResponseStatusException(HttpStatus.CONFLICT, "Selected batch is expired: " + medicine.getBatchNo());
			}
			if (i.getBatchNo() != null && !i.getBatchNo().isBlank()
					&& !Objects.equals(
							medicine.getBatchNo() == null ? "" : medicine.getBatchNo().trim().toLowerCase(),
							i.getBatchNo().trim().toLowerCase())) {
				throw new ResponseStatusException(HttpStatus.CONFLICT, "Selected batch does not match the medicine record");
			}
			if (i.getUnitPrice() == null || i.getUnitPrice() < 0) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medicine price cannot be negative");
			}

			int currentStock = medicine.getStockQuantity() == null ? 0 : medicine.getStockQuantity();
			if (currentStock < i.getQuantity()) {
				throw new ResponseStatusException(
						HttpStatus.CONFLICT,
						"Insufficient stock for " + medicine.getMedicineName() + " (batch " + medicine.getBatchNo() + ")");
			}

			PharmacySaleItem item = new PharmacySaleItem();
			item.setSaleId(savedSale.getId());
			item.setMedicineId(medicine.getId());
			item.setMedicineName(medicine.getMedicineName());
			item.setQuantity(i.getQuantity());
			item.setBatchNo(medicine.getBatchNo());
			item.setExpiryDate(medicine.getExpiryDate());
			item.setUnitPrice(i.getUnitPrice());
			item.setGstPercent(i.getGstPercent());
			item.setSubtotal(i.getSubtotal());
			itemRepo.save(item);

			medicine.setStockQuantity(currentStock - i.getQuantity());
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