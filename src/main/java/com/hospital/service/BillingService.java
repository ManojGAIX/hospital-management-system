package com.hospital.service;

import com.fasterxml.jackson.databind.introspect.TypeResolutionContext.Empty;

import com.hospital.dto.AdditionalChargeDTO;
import com.hospital.dto.BillDTO;
import com.hospital.dto.BillDTO.LineItem;
import com.hospital.dto.InvoiceDetailsDTO;
import com.hospital.enums.PaymentMode;
import com.hospital.model.*;
import com.hospital.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.hospital.model.PrescriptionItem;

import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class BillingService {

	@Autowired
	private BedAssignmentRepository assignRepo;
	@Autowired
	private BedRepository bedRepo;
	@Autowired
	private ScanReportRepository scanRepo;
	@Autowired
	private LabTestService labTestService;
	@Autowired
	private PrescriptionService prescriptionService;
	@Autowired
	private ConfigService configService;
	@Autowired
	private PatientRepository patientRepo;
	@Autowired
	private LabTestRepository labTestRepo;
	@Autowired
	private PrescriptionRepository prescriptionRepo;
	@Autowired
	private MedicineRepository medicineRepo;
	@Autowired
	private InvoiceRepository invoiceRepository;

	@Autowired
	private PatientVisitRepository patientVisitRepo;
	
	@Autowired InvoiceLineItemRepository lineItemRepo;
	@Autowired PhysioSessionRepository physioRepo;
	@Autowired private AppointmentRepository appointmentRepo;
	@Autowired private AppointmentPaymentRepository appointmentPaymentRepo;

	public BillDTO fetchInvoiceDetails(Long visitId, Long bedId) {

		BillDTO dto = new BillDTO();

		// ==========================================
		// FETCH VISIT
		// ==========================================

		PatientVisit visit = patientVisitRepo.findById(visitId)
				.orElseThrow(() -> new RuntimeException("Visit not found"));

		Long patientId = visit.getPatientId();

		// ==========================================
		// GENERATE INVOICE NUMBER
		// ==========================================

		long nextId = invoiceRepository.count() + 1;

		int currentYear = LocalDate.now().getYear();

		String invoiceNumber = String.format("INV-%d-%04d", currentYear, nextId);

		dto.setInvoiceNumber(invoiceNumber);

		// ==========================================
		// VISIT DETAILS
		// ==========================================

		dto.setVisitId(visitId);

		dto.setVisitNumber(visit.getVisitNumber());

		dto.setPatientName(visit.getPatientName());

		// ==========================================
		// CONSULTATION FEE
		// ==========================================

		dto.setConsultationFee(configService.getConsultationFee());

		// ==========================================
		// ADMISSION FEE
		// ==========================================

		Double admissionFee = 0.0;

		if ("IP".equalsIgnoreCase(visit.getVisitType())) {
			admissionFee = configService.getConfigAmount("ADMISSION_FEE");
		}

		dto.setAdmissionFee(admissionFee);

		// ==========================================
		// BED LOGIC
		// ==========================================

		Double bedTotal = 0.0;

		// AUTO FIND ACTIVE BED

	//	if (bedId == null || bedId <= 0) {

			BedAssignment activeAssign = assignRepo.findByVisitIdAndDischargeDateIsNull(visitId);

			if (activeAssign != null) {

				bedId = activeAssign.getBedId();
			}
	//	}

		// CALCULATE BED CHARGE

		if (bedId != null && bedId > 0) {

			BedAssignment assign = assignRepo.findByBedIdAndDischargeDateIsNull(bedId);

			if (assign != null) {

				Bed bed = bedRepo.findById(bedId).orElse(null);

				if (bed != null) {

					long days = ChronoUnit.DAYS.between(
					        assign.getAdmissionDate(),
					        LocalDate.now()
					) + 1;

					bedTotal = days * bed.getPricePerDay();
				}
			}
		}

		dto.setBedCharge(bedTotal);

		// ==========================================
		// LAB TEST ITEMS
		// ==========================================

		List<LabTest> tests = labTestRepo.findByVisitIdAndBilledFalse(visitId);

		List<BillDTO.LineItem> labLines = tests.stream()
				.map(t -> new BillDTO.LineItem(t.getTestName(), t.getAmount(), 1, t.getAmount()))
				.collect(Collectors.toList());

		dto.setLabItems(labLines);

		// ==========================================
		// PRESCRIPTION ITEMS
		// ==========================================

		List<Prescription> prescriptions =
		        prescriptionRepo.findByVisitIdAndBilledFalse(visitId);

		List<BillDTO.LineItem> medLines = new ArrayList<>();

		for (Prescription prescription : prescriptions) {

		    if (prescription.getItems() == null)
		        continue;

		    for (PrescriptionItem item : prescription.getItems()) {

		        Double unitPrice = item.getPrice() != null
		                ? item.getPrice()
		                : 0.0;

		        Integer quantity = item.getQuantity() != null
		                ? item.getQuantity()
		                : 1;

		        Double subtotal = unitPrice * quantity;

		        medLines.add(
		                new BillDTO.LineItem(
		                        item.getMedicineName(),
		                        unitPrice,
		                        quantity,
		                        subtotal
		                )
		        );
		    }
		}

		dto.setMedicineItems(medLines);
		
		// ==========================================
		// PHYSIOTHERAPY ITEMS
		// ==========================================

		List<PhysioSession> physioSessions =
		        physioRepo.findByVisitIdAndBilledFalse(visitId);

		List<BillDTO.LineItem> physioLines =
		        physioSessions.stream()
		        .map(p -> new BillDTO.LineItem(
		                p.getTherapyType(),
		                p.getSessionFees(),
		                1,
		                p.getSessionFees()
		        ))
		        .collect(Collectors.toList());

		dto.setPhysioItems(physioLines);
		
		Double physioTotal =
		        physioLines.stream()
		        .mapToDouble(BillDTO.LineItem::getSubtotal)
		        .sum();

		// ==========================================
		// OPD CHARGES (UNPAID APPOINTMENT FEES)
		// ==========================================
		List<BillDTO.LineItem> opdLines = new ArrayList<>();
		if (visit.getVisitNumber() != null) {
			List<Appointment> apps = appointmentRepo.findByPatientIdOrderByIdDesc(patientId);
			Appointment appointment = apps.stream()
					.filter(a -> visit.getVisitNumber().equalsIgnoreCase(a.getVisitNumber()))
					.findFirst()
					.orElse(null);
			if (appointment != null) {
				List<AppointmentPayment> payments = appointmentPaymentRepo.findByAppointmentId(appointment.getId());
				for (AppointmentPayment payment : payments) {
					if ("UNPAID".equalsIgnoreCase(payment.getPaymentStatus()) || "PENDING".equalsIgnoreCase(payment.getPaymentStatus())) {
						opdLines.add(new BillDTO.LineItem(
								payment.getChargeName().replaceAll("_", " "),
								payment.getAmount(),
								1,
								payment.getAmount()
						));
					}
				}
			}
		}
		dto.setOpdItems(opdLines);
		Double opdTotal = opdLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();
		
		// ==========================================
		// FINAL TOTAL
		// ==========================================

		Double labTotal = labLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();

		Double medicineTotal = medLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();

		Double discount = 0.0;

		dto.setDiscount(discount);

		Double finalTotal = admissionFee + bedTotal + labTotal + medicineTotal + physioTotal + opdTotal - discount;

		dto.setTotalAmount(finalTotal);

		return dto;
	}

	public BillDTO calculateDetailedBill(Long visitId, Long bedId, List<AdditionalChargeDTO> additionalCharges, 
			Double subtotal , Double discount, String paymentMode) {
		return calculateDetailedBill(visitId, bedId, additionalCharges, subtotal, discount, paymentMode, null);
	}

	@Transactional
	public BillDTO calculateDetailedBill(Long visitId, Long bedId, List<AdditionalChargeDTO> additionalCharges, 
			Double subtotal , Double discount, String paymentMode, String idempotencyKey) {

		if (idempotencyKey != null && !idempotencyKey.trim().isEmpty()) {
			Optional<Invoice> existing = invoiceRepository.findByIdempotencyKey(idempotencyKey.trim());
			if (existing.isPresent()) {
				Invoice inv = existing.get();
				BillDTO existingDto = new BillDTO();
				existingDto.setInvoiceNumber(inv.getInvoiceNumber());
				existingDto.setVisitId(inv.getVisitId());
				existingDto.setVisitNumber(inv.getVisitNumber());
				existingDto.setPatientName(inv.getPatientName());
				existingDto.setSubtotal(inv.getSubtotal());
				existingDto.setDiscount(inv.getDiscount());
				existingDto.setTotalAmount(inv.getTotalAmount());
				if (inv.getPaymentMode() != null) {
					existingDto.setPaymentMode(inv.getPaymentMode().name());
				}
				return existingDto;
			}
		}

		BillDTO dto = new BillDTO();
		
		dto.setAdditionalCharges(additionalCharges);

		// ==========================================
		// FETCH VISIT
		// ==========================================

		PatientVisit visit = patientVisitRepo.findById(visitId)
				.orElseThrow(() -> new RuntimeException("Visit not found"));

		Long patientId = visit.getPatientId();

		// ==========================================
		// GENERATE INVOICE NUMBER
		// ==========================================

		long nextId = invoiceRepository.count() + 1;

		int currentYear = LocalDate.now().getYear();

		String invoiceNumber = String.format("INV-%d-%04d", currentYear, nextId);

		dto.setInvoiceNumber(invoiceNumber);

		// ==========================================
		// VISIT DETAILS
		// ==========================================

		dto.setVisitId(visitId);

		dto.setVisitNumber(visit.getVisitNumber());

		dto.setPatientName(visit.getPatientName());

		// ==========================================
		// CONSULTATION FEE
		// ==========================================

		dto.setConsultationFee(configService.getConsultationFee());

		// ==========================================
		// ADMISSION FEE
		// ==========================================

		Double admissionFee = 0.0;

		if ("IP".equalsIgnoreCase(visit.getVisitType())) {
			admissionFee = configService.getConfigAmount("ADMISSION_FEE");
		}

		dto.setAdmissionFee(admissionFee);

		// ==========================================
		// BED + PATIENT LOGIC
		// ==========================================

		Double bedTotal = 0.0;

		// FIND ACTIVE BED AUTOMATICALLY

		if (bedId == null || bedId <= 0) {

			BedAssignment activeAssign = assignRepo.findByVisitIdAndDischargeDateIsNull(visitId);

			if (activeAssign != null) {

				bedId = activeAssign.getBedId();
			}
		}

		// CALCULATE BED CHARGE

		if (bedId != null && bedId > 0) {

			BedAssignment assign = assignRepo.findByBedIdAndDischargeDateIsNull(bedId);

			if (assign != null) {

				Bed bed = bedRepo.findById(bedId).orElseThrow(() -> new RuntimeException("Bed not found"));

				if (bed != null) {

					long days = ChronoUnit.DAYS.between(
					        assign.getAdmissionDate(),
					        LocalDate.now()
					) + 1;

					bedTotal = days * bed.getPricePerDay();
				}
			}  
		}

		dto.setBedCharge(bedTotal);

		// ==========================================
		// LAB ITEMS
		// ==========================================

		List<LabTest> tests = labTestRepo.findByVisitIdAndBilledFalse(visitId);

		List<BillDTO.LineItem> labLines = tests.stream().map(t -> {

			// ==============================
			// MARK AS BILLED
			// ==============================

			t.setBilled(true);

			labTestRepo.save(t);

			// ==============================
			// RETURN LINE ITEM
			// ==============================

			return new BillDTO.LineItem(t.getTestName(), t.getAmount(), 1, t.getAmount());

		}).collect(Collectors.toList());

		dto.setLabItems(labLines);

		// ==========================================
		// PRESCRIPTION ITEMS
		// ==========================================

		List<Prescription> prescriptions =
		        prescriptionRepo.findByVisitIdAndBilledFalse(visitId);

		List<BillDTO.LineItem> medLines = new ArrayList<>();

		for (Prescription prescription : prescriptions) {

		    if (prescription.getItems() == null)
		        continue;

		    for (PrescriptionItem item : prescription.getItems()) {

		        Double unitPrice =
		                item.getPrice() != null
		                ? item.getPrice()
		                : 0.0;

		        Integer finalQuantity =
		                item.getQuantity() != null
		                ? item.getQuantity()
		                : 1;

		        Medicine medicine =
		                medicineRepo.findById(item.getMedicineId())
		                .orElseThrow(() ->
		                        new RuntimeException(
		                                "Medicine not found: "
		                                + item.getMedicineName()));

		        Integer currentStock =
		                medicine.getStockQuantity() == null
		                ? 0
		                : medicine.getStockQuantity();

		        if (currentStock < finalQuantity) {

		            throw new RuntimeException(
		                    "Insufficient stock for medicine: "
		                    + medicine.getMedicineName()
		                    + " | Available: "
		                    + currentStock
		                    + " | Required: "
		                    + finalQuantity);
		        }

		        medicine.setStockQuantity(
		                currentStock - finalQuantity);

		        if (medicine.getStockQuantity()
		                <= medicine.getMinimumStockLevel()) {

		            System.out.println(
		                    "LOW STOCK ALERT: "
		                    + medicine.getMedicineName());
		        }

		        medicineRepo.save(medicine);

		        Double subtotalPresc =
		                unitPrice * finalQuantity;

		        medLines.add(
		                new BillDTO.LineItem(
		                        item.getMedicineName(),
		                        unitPrice,
		                        finalQuantity,
		                        subtotalPresc
		                ));
		    }

		    prescription.setBilled(true);

		    prescriptionRepo.save(prescription);
		}

		dto.setMedicineItems(medLines);
		
		
		// ==========================================
		// PHYSIOTHERAPY ITEMS
		// ==========================================

				List<PhysioSession> physioSessions =
				        physioRepo.findByVisitIdAndBilledFalse(visitId);

				List<BillDTO.LineItem> physioLines =
				        physioSessions.stream()
				        .map(p -> new BillDTO.LineItem(
				                p.getTherapyType(),
				                p.getSessionFees(),
				                1,
				                p.getSessionFees()
				        ))
				        .collect(Collectors.toList());

				dto.setPhysioItems(physioLines);
				
				Double physioTotal =
				        physioLines.stream()
				        .mapToDouble(BillDTO.LineItem::getSubtotal)
				        .sum();
				
				

		// ==========================================
		// TOTAL CALCULATION
		// ==========================================

		Double labTotal = labLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();

		Double medicineTotal = medLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();
		
		Double additionalTotal = additionalCharges == null
		        ? 0.0
		        : additionalCharges.stream()
		            .mapToDouble(charge -> {
		            	int quantity = getAdditionalChargeQuantity(charge);
		            	Double unitAmount = charge.getUnitAmount();
		            	Double amount = unitAmount != null
		            	        ? unitAmount
		            	        : charge.getAmount();
		            	return (amount == null ? 0.0 : amount) * quantity;
		            })
		            .sum();
		
		// ==========================================
		// OPD CHARGES (UNPAID APPOINTMENT FEES)
		// ==========================================
		List<BillDTO.LineItem> opdLines = new ArrayList<>();
		if (visit.getVisitNumber() != null) {
			List<Appointment> apps = appointmentRepo.findByPatientIdOrderByIdDesc(patientId);
			Appointment appointment = apps.stream()
					.filter(a -> visit.getVisitNumber().equalsIgnoreCase(a.getVisitNumber()))
					.findFirst()
					.orElse(null);
			if (appointment != null) {
				List<AppointmentPayment> payments = appointmentPaymentRepo.findByAppointmentId(appointment.getId());
				for (AppointmentPayment payment : payments) {
					if ("UNPAID".equalsIgnoreCase(payment.getPaymentStatus()) || "PENDING".equalsIgnoreCase(payment.getPaymentStatus())) {
						opdLines.add(new BillDTO.LineItem(
								payment.getChargeName().replaceAll("_", " "),
								payment.getAmount(),
								1,
								payment.getAmount()
						));
						// Mark as paid
						payment.setPaymentStatus("PAID");
						payment.setPaymentDate(LocalDateTime.now());
						try {
							payment.setPaymentMode(PaymentMode.valueOf(paymentMode.toUpperCase()));
						} catch (Exception e) {
							payment.setPaymentMode(PaymentMode.CASH);
						}
						appointmentPaymentRepo.save(payment);
					}
				}
			}
		}
		dto.setOpdItems(opdLines);
		Double opdTotal = opdLines.stream().mapToDouble(BillDTO.LineItem::getSubtotal).sum();
	
		double calculatedSubtotal =
		        medicineTotal +
		        labTotal +
		        physioTotal +
		        bedTotal +
		   //     admissionFee +
		        opdTotal +
		        additionalTotal;

		discount = discount == null ? 0.0 : discount;

		dto.setDiscount(discount);

		double grandTotal = calculatedSubtotal - discount;

		dto.setSubtotal(calculatedSubtotal);
		dto.setDiscount(discount);
		dto.setTotalAmount(grandTotal);
		
		// ==========================================
		// SAVE INVOICE
		// ==========================================

		Invoice invoice = new Invoice();

		invoice.setInvoiceNumber(dto.getInvoiceNumber());

		invoice.setVisitId(visitId);

		invoice.setVisitNumber(visit.getVisitNumber());

		invoice.setPatientId(patientId);
		
		invoice.setSubtotal(calculatedSubtotal);
		invoice.setDiscount(discount);
		invoice.setTotalAmount(grandTotal);
		invoice.setMobileNo(visit.getMobile());
		invoice.setPatientName(visit.getPatientName());

		invoice.setInvoiceDate(LocalDateTime.now());
		
		invoice.setPaymentMode(
		        PaymentMode.valueOf(
		        		paymentMode));

		// PDF PATH

		String filePath = "invoices/" + dto.getInvoiceNumber() + ".pdf";

		invoice.setPdfPath(filePath);
		invoice.setIdempotencyKey(idempotencyKey);

		Invoice savedInvoice = invoiceRepository.saveAndFlush(invoice);
		
		
		
		// ADMISSION CHARGES LINEITEM
		if (admissionFee != null && admissionFee > 0) {

		    InvoiceLineItem admission = new InvoiceLineItem();

		    admission.setInvoiceId(savedInvoice.getId());
		    admission.setItemType("ADMISSION");
		    admission.setItemName("Admission Fee");
		    admission.setUnitPrice(admissionFee);
		    admission.setQuantity(1);
		    admission.setSubtotal(admissionFee);

		    lineItemRepo.save(admission);
		}
		
		
		
		// BED CHARGES LINEITEM
		
		if (bedId != null && bedId > 0) {

			BedAssignment assign = assignRepo.findByBedIdAndDischargeDateIsNull(bedId);

			if (assign != null) {

				Bed bed = bedRepo.findById(bedId).orElseThrow(() -> new RuntimeException("Bed not found"));

				long days = ChronoUnit.DAYS.between(assign.getAdmissionDate(), LocalDate.now());

				bedTotal = (days <= 0 ? 1 : days) * bed.getPricePerDay();
				
				InvoiceLineItem bedLine = new InvoiceLineItem();

				bedLine.setInvoiceId(savedInvoice.getId());
				bedLine.setItemType("BED");
				bedLine.setItemName(bed.getBedNumber());

				bedLine.setUnitPrice(bed.getPricePerDay());
				bedLine.setQuantity((int) days);

				bedLine.setSubtotal(bedTotal);

				lineItemRepo.save(bedLine);
			}  
		}
		
		
		// LAB CHARGES LINEITEM
		if(tests != null) {
		for (LabTest test : tests) {

		    InvoiceLineItem line =
		            new InvoiceLineItem();

		    line.setInvoiceId(savedInvoice.getId());
		    line.setItemType("LAB");
		    line.setItemName(test.getTestName());

		    line.setUnitPrice(test.getAmount());
		    line.setQuantity(1);
		    line.setSubtotal(test.getAmount());

		    lineItemRepo.save(line);
		}
		}
		
		
		// Additional charges LINE ITEMS
		if (additionalCharges != null) {

		    for (AdditionalChargeDTO charge : additionalCharges) {

		        InvoiceLineItem line = new InvoiceLineItem();
		        int quantity = getAdditionalChargeQuantity(charge);
		        Double unitPrice = charge.getUnitAmount() != null
		        		? charge.getUnitAmount()
		        		: charge.getAmount();
		        Double lineSubtotal = (unitPrice == null ? 0.0 : unitPrice) * quantity;

		        line.setInvoiceId(savedInvoice.getId());
		        line.setItemType("ADDITIONAL");
		        line.setItemName(charge.getChargeName());
		        line.setUnitPrice(unitPrice);
		        line.setQuantity(quantity);
		        line.setSubtotal(lineSubtotal);

		        lineItemRepo.save(line);
		    }
		}
		
		// ==========================================
		// MEDICINE LINE ITEMS
		// ==========================================

		if (prescriptions != null) {

		    for (Prescription prescription : prescriptions) {

		        if (prescription.getItems() == null)
		            continue;

		        for (PrescriptionItem item : prescription.getItems()) {

		            Double unitPrice =
		                    item.getPrice() != null
		                    ? item.getPrice()
		                    : 0.0;

		            Integer quantity =
		                    item.getQuantity() != null
		                    ? item.getQuantity()
		                    : 1;

		            Double subtotalMed =
		                    unitPrice * quantity;

		            InvoiceLineItem line =
		                    new InvoiceLineItem();

		            line.setInvoiceId(savedInvoice.getId());

		            line.setItemType("MEDICINE");

		            line.setItemName(
		                    item.getMedicineName());

		            line.setUnitPrice(unitPrice);

		            line.setQuantity(quantity);

		            line.setSubtotal(subtotalMed);

		            lineItemRepo.save(line);
		        }
		    }
		}

	//	dto.setMedicineItems(medLineItems);
		
		
		// Physio 
		
		if(dto.getPhysioItems() != null) {
		
				for(LineItem p : dto.getPhysioItems()) {
					
					InvoiceLineItem item =
					        new InvoiceLineItem();

					item.setInvoiceId(savedInvoice.getId());

					item.setItemType("PHYSIOTHERAPY");

					item.setItemName(p.getName());

					item.setQuantity(1);

					item.setUnitPrice(p.getUnitPrice());

					item.setSubtotal(p.getSubtotal());

					lineItemRepo.save(item);
				}
		}
		
		// OPD CHARGES LINEITEM
		if (dto.getOpdItems() != null) {
			for (LineItem o : dto.getOpdItems()) {
				InvoiceLineItem item = new InvoiceLineItem();
				item.setInvoiceId(savedInvoice.getId());
				item.setItemType("OPD");
				item.setItemName(o.getName());
				item.setQuantity(1);
				item.setUnitPrice(o.getUnitPrice());
				item.setSubtotal(o.getSubtotal());
				lineItemRepo.save(item);
			}
		}

		// ==========================================
		// CLOSE VISIT
		// ==========================================

	//	visit.setStatus("CLOSED");

		patientVisitRepo.save(visit);

		return dto;
	}

	private int getAdditionalChargeQuantity(AdditionalChargeDTO charge) {
		Integer quantity = charge.getQuantity() != null
				? charge.getQuantity()
				: charge.getQty();
		return quantity == null || quantity < 1 ? 1 : quantity;
	}
	
	public InvoiceDetailsDTO getInvoiceDetails(Long invoiceId) {

        Invoice invoice = invoiceRepository
                .findById(invoiceId)
                .orElseThrow();

        List<InvoiceLineItem> items =
                lineItemRepo.findByInvoiceId(invoiceId);

        InvoiceDetailsDTO dto =
                new InvoiceDetailsDTO();

        dto.setInvoice(invoice);
        dto.setItems(items);

        return dto;
    }

}
