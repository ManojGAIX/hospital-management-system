package com.hospital.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;
import java.util.List;
import java.time.LocalDate;

import com.hospital.dto.PharmacyPurchaseDTO;
import com.hospital.model.Medicine;
import com.hospital.model.PharmacyPurchase;
import com.hospital.model.PharmacyPurchaseItem;
import com.hospital.repository.MedicineRepository;
import com.hospital.repository.PharmacyPurchaseItemRepository;
import com.hospital.repository.PharmacyPurchaseRepository;

@Service
public class PharmacyPurchaseService {

    @Autowired
    private PharmacyPurchaseRepository purchaseRepo;

    @Autowired
    private PharmacyPurchaseItemRepository itemRepo;

    @Autowired
    private MedicineRepository medicineRepo;
    
    @Autowired
    private MedicineService medicineService;

    private String normalizeText(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }

    private Medicine resolveMedicineForRow(
            PharmacyPurchaseDTO.Item row,
            PharmacyPurchase purchase,
            int receivedStock) {

        String batchNo = row.getBatchNo() == null ? null : row.getBatchNo().trim();
        String medicineName = normalizeText(row.getMedicineName());
        if (batchNo == null || batchNo.isEmpty() || medicineName == null || medicineName.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medicine name and batch number are required");
        }
        if (row.getExpiryDate() == null || !row.getExpiryDate().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Batch expiry date must be in the future");
        }
        if (receivedStock <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Received quantity must be greater than zero");
        }

        Medicine existingBatchMedicine = null;
        if (row.getMedicineId() != null) {
            Medicine selected = medicineRepo.findByIdForUpdate(row.getMedicineId()).orElse(null);
            if (selected != null && Objects.equals(normalizeText(selected.getBatchNo()), batchNo.toLowerCase())) {
                existingBatchMedicine = selected;
            }
        }
        if (existingBatchMedicine == null) {
            List<Medicine> sameNameAndBatch = medicineRepo
                    .findAllByMedicineNameAndBatchNoForUpdate(row.getMedicineName(), batchNo);
            Medicine base = row.getMedicineId() == null
                    ? null
                    : medicineRepo.findById(row.getMedicineId()).orElse(null);
            List<Medicine> candidates = sameNameAndBatch.stream()
                    .filter(candidate -> base == null
                            || Objects.equals(
                                    normalizeText(candidate.getManufacturer()),
                                    normalizeText(base.getManufacturer())))
                    .toList();
            if (candidates.size() > 1) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Multiple batches match this medicine and batch number");
            }
            existingBatchMedicine = candidates.isEmpty() ? null : candidates.get(0);
        }

        if (existingBatchMedicine != null) {
            int currentStock = existingBatchMedicine.getStockQuantity() == null
                    ? 0
                    : existingBatchMedicine.getStockQuantity();
            existingBatchMedicine.setStockQuantity(currentStock + receivedStock);
            existingBatchMedicine.setExpiryDate(row.getExpiryDate());
            if (row.getBarcode() != null && !row.getBarcode().isBlank()) {
                existingBatchMedicine.setBarcode(row.getBarcode().trim());
            }
            return existingBatchMedicine;
        }

        Medicine baseMedicine = null;
        if (row.getMedicineId() != null) {
            baseMedicine = medicineRepo.findById(row.getMedicineId()).orElse(null);
        }

        Medicine medicine = new Medicine();
        if (baseMedicine != null) {
            medicine.setMedicineName(baseMedicine.getMedicineName());
            medicine.setManufacturer(baseMedicine.getManufacturer());
            medicine.setPrice(baseMedicine.getPrice());
            medicine.setDosageType(baseMedicine.getDosageType());
            medicine.setMinimumStockLevel(baseMedicine.getMinimumStockLevel());
            medicine.setBarcode(row.getBarcode() == null || row.getBarcode().isBlank()
                    ? baseMedicine.getBarcode()
                    : row.getBarcode().trim());
            medicine.setGenericName(baseMedicine.getGenericName());
            medicine.setItemCode(baseMedicine.getItemCode());
            medicine.setCategory(baseMedicine.getCategory());
            medicine.setUnit(baseMedicine.getUnit());
            medicine.setManufacturingDate(baseMedicine.getManufacturingDate());
            medicine.setRackLocation(baseMedicine.getRackLocation());
            medicine.setStatus(baseMedicine.getStatus());
            medicine.setRemarks(baseMedicine.getRemarks());
            medicine.setReorderLevel(baseMedicine.getReorderLevel());
        }

        if (medicineName != null && !medicineName.isEmpty()) {
            medicine.setMedicineName(row.getMedicineName().trim());
        }
        if (batchNo != null && !batchNo.isEmpty()) {
            medicine.setBatchNo(batchNo.toUpperCase());
        }
        medicine.setStockQuantity(receivedStock);

        // Ensure itemCode exists (server-side generation)
        if (medicine.getItemCode() == null || medicine.getItemCode().trim().isEmpty()) {
            String generated = medicineService.generateItemCode(medicine.getMedicineName(), medicine.getBatchNo());
            medicine.setItemCode(generated);
        }

        if (row.getExpiryDate() != null) {
            medicine.setExpiryDate(row.getExpiryDate());
        }
        if (row.getPurchaseRate() != null) {
            medicine.setPurchasePrice(row.getPurchaseRate());
        }
        if (row.getMrp() != null) {
            medicine.setMrp(row.getMrp());
        }
        if (row.getGstPercent() != null) {
            medicine.setGstPercent(row.getGstPercent());
        }
        if (row.getHsnCode() != null) {
            medicine.setHsnCode(row.getHsnCode());
        }
        if (purchase.getSupplierName() != null) {
            medicine.setSupplier(purchase.getSupplierName());
        }

        return medicine;
    }

    @Transactional
    public PharmacyPurchase savePurchase(
            PharmacyPurchaseDTO dto) {

        PharmacyPurchase purchase = createPurchase(dto, "POSTED");
        purchase.setPostedAt(LocalDateTime.now());
        purchase = purchaseRepo.save(purchase);
        List<PharmacyPurchaseItem> items = saveItems(purchase.getId(), dto.getItems());
        applyStock(purchase, items);
        return purchase;
    }

    @Transactional
    public PharmacyPurchase saveDraft(PharmacyPurchaseDTO dto) {
        PharmacyPurchase purchase = createPurchase(dto, "DRAFT");
        purchase = purchaseRepo.save(purchase);
        saveItems(purchase.getId(), dto.getItems());
        return purchase;
    }

    @Transactional
    public PharmacyPurchase postPurchase(Long purchaseId) {
        PharmacyPurchase purchase = purchaseRepo.findByIdForUpdate(purchaseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GRN not found"));
        String status = effectiveStatus(purchase);
        if ("POSTED".equals(status)) {
            return purchase;
        }
        if (!"DRAFT".equals(status)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only draft GRNs can be posted");
        }

        applyStock(purchase, itemRepo.findByPurchaseId(purchaseId));
        purchase.setStatus("POSTED");
        purchase.setPostedAt(LocalDateTime.now());
        return purchaseRepo.save(purchase);
    }

    @Transactional
    public PharmacyPurchase updatePurchase(Long purchaseId,
            PharmacyPurchaseDTO dto) {

        PharmacyPurchase purchase = purchaseRepo.findByIdForUpdate(purchaseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GRN not found"));
        if (!"DRAFT".equals(effectiveStatus(purchase))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only draft GRNs can be edited");
        }

        List<PharmacyPurchaseItem> oldItems = itemRepo.findByPurchaseId(purchaseId);
        if (oldItems != null && !oldItems.isEmpty()) {
            itemRepo.deleteAll(oldItems);
        }

        copyPurchaseFields(dto, purchase);
        purchase = purchaseRepo.save(purchase);
        saveItems(purchaseId, dto.getItems());
        return purchase;
    }

    @Transactional
    public PharmacyPurchase cancelPurchase(Long purchaseId) {
        PharmacyPurchase purchase = purchaseRepo.findByIdForUpdate(purchaseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GRN not found"));
        String status = effectiveStatus(purchase);
        if ("CANCELLED".equals(status)) {
            return purchase;
        }
        if (!"POSTED".equals(status)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only posted GRNs can be cancelled");
        }

        adjustStockForOldItems(itemRepo.findByPurchaseId(purchaseId));
        purchase.setStatus("CANCELLED");
        purchase.setCancelledAt(LocalDateTime.now());
        return purchaseRepo.save(purchase);
    }

    @Transactional
    public void deleteDraft(Long purchaseId) {
        PharmacyPurchase purchase = purchaseRepo.findByIdForUpdate(purchaseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GRN not found"));
        if (!"DRAFT".equals(effectiveStatus(purchase))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only draft GRNs can be deleted");
        }
        itemRepo.deleteAll(itemRepo.findByPurchaseId(purchaseId));
        purchaseRepo.delete(purchase);
    }

    private void adjustStockForOldItems(List<PharmacyPurchaseItem> oldItems) {
        if (oldItems == null || oldItems.isEmpty()) {
            return;
        }

        for (PharmacyPurchaseItem oldItem : oldItems) {
            Medicine existingBatchMedicine = null;
            if (oldItem.getMedicineId() != null) {
                Medicine byId = medicineRepo.findByIdForUpdate(oldItem.getMedicineId()).orElse(null);
                if (byId != null && Objects.equals(
                        normalizeText(byId.getBatchNo()),
                        normalizeText(oldItem.getBatchNo()))) {
                    existingBatchMedicine = byId;
                }
            }
            if (existingBatchMedicine == null
                    && oldItem.getMedicineName() != null
                    && !oldItem.getMedicineName().trim().isEmpty()
                    && oldItem.getBatchNo() != null) {
                existingBatchMedicine = medicineRepo
                        .findAllByMedicineNameAndBatchNoForUpdate(oldItem.getMedicineName(), oldItem.getBatchNo())
                        .stream()
                        .findFirst()
                        .orElse(null);
            }

            if (existingBatchMedicine == null) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Cannot reverse stock for GRN item " + oldItem.getMedicineName() + " / " + oldItem.getBatchNo());
            }

            int currentStock = existingBatchMedicine.getStockQuantity() == null
                    ? 0
                    : existingBatchMedicine.getStockQuantity();
            int reduction = (oldItem.getQuantity() == null ? 0 : oldItem.getQuantity())
                    + (oldItem.getFreeQuantity() == null ? 0 : oldItem.getFreeQuantity());
            if (currentStock < reduction) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Cannot reverse GRN stock because some units have already been consumed");
            }
            existingBatchMedicine.setStockQuantity(currentStock - reduction);
            medicineRepo.saveAndFlush(existingBatchMedicine);
        }
    }

    private PharmacyPurchase createPurchase(PharmacyPurchaseDTO dto, String status) {
        validatePurchase(dto);
        PharmacyPurchase purchase = new PharmacyPurchase();
        copyPurchaseFields(dto, purchase);
        purchase.setCreatedDate(LocalDateTime.now());
        purchase.setStatus(status);
        return purchase;
    }

    private void copyPurchaseFields(PharmacyPurchaseDTO dto, PharmacyPurchase purchase) {
        purchase.setGrnNumber(dto.getGrnNumber());
        purchase.setSupplierId(dto.getSupplierId());
        purchase.setSupplierName(dto.getSupplierName());
        purchase.setBillNumber(dto.getBillNumber());
        purchase.setBillDate(dto.getBillDate());
        purchase.setPoNumber(dto.getPoNumber());
        purchase.setChallanNumber(dto.getChallanNumber());
        purchase.setSubtotal(dto.getSubtotal());
        purchase.setGstAmount(dto.getGstAmount());
        purchase.setDiscount(dto.getDiscountAmount());
        purchase.setFinalAmount(dto.getTotalAmount());
    }

    private List<PharmacyPurchaseItem> saveItems(Long purchaseId, List<PharmacyPurchaseDTO.Item> rows) {
        validatePurchaseRows(rows);
        return rows.stream().map(row -> {
            PharmacyPurchaseItem item = new PharmacyPurchaseItem();
            item.setPurchaseId(purchaseId);
            item.setMedicineId(row.getMedicineId());
            item.setMedicineName(row.getMedicineName());
            item.setBatchNo(row.getBatchNo());
            item.setBarcode(row.getBarcode());
            item.setExpiryDate(row.getExpiryDate());
            item.setQuantity(row.getQuantity());
            item.setFreeQuantity(row.getFreeQuantity());
            item.setPurchaseRate(row.getPurchaseRate());
            item.setMrp(row.getMrp());
            item.setGstPercent(row.getGstPercent());
            item.setDiscountPercent(row.getDiscountPercent());
            item.setHsnCode(row.getHsnCode());
            item.setAmount(row.getAmount());
            return itemRepo.save(item);
        }).toList();
    }

    private void applyStock(PharmacyPurchase purchase, List<PharmacyPurchaseItem> items) {
        for (PharmacyPurchaseItem item : items) {
            PharmacyPurchaseDTO.Item row = new PharmacyPurchaseDTO.Item();
            row.setMedicineId(item.getMedicineId());
            row.setMedicineName(item.getMedicineName());
            row.setBatchNo(item.getBatchNo());
            row.setBarcode(item.getBarcode());
            row.setExpiryDate(item.getExpiryDate());
            row.setQuantity(item.getQuantity());
            row.setFreeQuantity(item.getFreeQuantity());
            row.setPurchaseRate(item.getPurchaseRate());
            row.setMrp(item.getMrp());
            row.setGstPercent(item.getGstPercent());
            row.setHsnCode(item.getHsnCode());
            int received = (item.getQuantity() == null ? 0 : item.getQuantity())
                    + (item.getFreeQuantity() == null ? 0 : item.getFreeQuantity());
            medicineRepo.saveAndFlush(resolveMedicineForRow(row, purchase, received));
        }
    }

    private void validatePurchase(PharmacyPurchaseDTO dto) {
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "GRN details are required");
        }
        validatePurchaseRows(dto.getItems());
    }

    private void validatePurchaseRows(List<PharmacyPurchaseDTO.Item> rows) {
        if (rows == null || rows.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one GRN item is required");
        }
        for (PharmacyPurchaseDTO.Item row : rows) {
            if (row == null || row.getMedicineName() == null || row.getMedicineName().isBlank()
                    || row.getBatchNo() == null || row.getBatchNo().isBlank()
                    || row.getExpiryDate() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Each GRN item requires a medicine, batch number, and expiry date");
            }
            int received = (row.getQuantity() == null ? 0 : row.getQuantity())
                    + (row.getFreeQuantity() == null ? 0 : row.getFreeQuantity());
            if (received <= 0 || (row.getQuantity() != null && row.getQuantity() < 0)
                    || (row.getFreeQuantity() != null && row.getFreeQuantity() < 0)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "GRN quantities must be positive");
            }
            if (row.getPurchaseRate() == null || row.getPurchaseRate() < 0
                    || (row.getMrp() != null && row.getMrp() < 0)
                    || (row.getGstPercent() != null && row.getGstPercent() < 0)
                    || (row.getDiscountPercent() != null && row.getDiscountPercent() < 0)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "GRN prices and tax values cannot be negative");
            }
        }
    }

    private String effectiveStatus(PharmacyPurchase purchase) {
        return purchase.getStatus() == null || purchase.getStatus().isBlank()
                ? "POSTED"
                : purchase.getStatus().trim().toUpperCase();
    }
}