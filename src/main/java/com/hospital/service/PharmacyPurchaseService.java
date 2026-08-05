package com.hospital.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.List;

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

        String batchNo = normalizeText(row.getBatchNo());
        String medicineName = normalizeText(row.getMedicineName());

        Medicine existingBatchMedicine = null;
        if (batchNo != null && !batchNo.isEmpty()) {
            if (row.getMedicineId() != null) {
                existingBatchMedicine = medicineRepo
                        .findByMedicineIdAndBatchNoIgnoreCase(row.getMedicineId(), row.getBatchNo())
                        .orElse(null);
            }
            if (existingBatchMedicine == null
                    && row.getMedicineName() != null && !row.getMedicineName().trim().isEmpty()) {
                existingBatchMedicine = medicineRepo
                        .findByMedicineNameAndBatchNoIgnoreCase(row.getMedicineName(), row.getBatchNo())
                        .orElse(null);
            }

            // Fallback: if there is exactly one medicine with same batch no, use it
            if (existingBatchMedicine == null) {
                java.util.List<Medicine> byBatch = medicineRepo.findByBatchNoIgnoreCase(row.getBatchNo());
                if (byBatch != null && byBatch.size() == 1) {
                    existingBatchMedicine = byBatch.get(0);
                }
            }
        }

        if (existingBatchMedicine != null) {
            int currentStock = existingBatchMedicine.getStockQuantity() == null
                    ? 0
                    : existingBatchMedicine.getStockQuantity();
            existingBatchMedicine.setStockQuantity(currentStock + receivedStock);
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
            medicine.setBarcode(baseMedicine.getBarcode());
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
            medicine.setMedicineName(medicineName);
        }
        if (batchNo != null && !batchNo.isEmpty()) {
            medicine.setBatchNo(batchNo);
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

    public PharmacyPurchase savePurchase(
            PharmacyPurchaseDTO dto) {

        PharmacyPurchase purchase =
                new PharmacyPurchase();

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

        purchase.setCreatedDate(
                LocalDateTime.now());

        purchase =
                purchaseRepo.save(purchase);

        Long purchaseId =
                purchase.getId();

        // ==========================
        // SAVE ITEMS
        // ==========================

        for (PharmacyPurchaseDTO.Item row
                : dto.getItems()) {

            PharmacyPurchaseItem item =
                    new PharmacyPurchaseItem();

            item.setPurchaseId(purchaseId);

            item.setMedicineId(row.getMedicineId());

            item.setMedicineName(
                    row.getMedicineName());

            item.setBatchNo(
                    row.getBatchNo());

            item.setExpiryDate(
                    row.getExpiryDate());

            item.setQuantity(
                    row.getQuantity());

            item.setFreeQuantity(
                    row.getFreeQuantity());

            item.setPurchaseRate(
                    row.getPurchaseRate());

            item.setMrp(
                    row.getMrp());

            item.setGstPercent(
                    row.getGstPercent());

            item.setDiscountPercent(
                    row.getDiscountPercent());

            item.setHsnCode(
                    row.getHsnCode());

            item.setAmount(
                    row.getAmount());

            itemRepo.save(item);

            // ==========================
            // STOCK UPDATE
            // ==========================

            int receivedStock =
                    (row.getQuantity() == null ? 0
                            : row.getQuantity())
                    +
                    (row.getFreeQuantity() == null ? 0
                            : row.getFreeQuantity());

            Medicine medicine = resolveMedicineForRow(row, purchase, receivedStock);
            medicineRepo.save(medicine);
        }

        return purchase;
    }

    public PharmacyPurchase updatePurchase(Long purchaseId,
            PharmacyPurchaseDTO dto) {

        PharmacyPurchase purchase = purchaseRepo.findById(purchaseId).orElse(null);
        if (purchase == null) {
            return null;
        }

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

        purchase = purchaseRepo.save(purchase);

        List<PharmacyPurchaseItem> oldItems = itemRepo.findByPurchaseId(purchaseId);
        adjustStockForOldItems(oldItems);
        if (oldItems != null && !oldItems.isEmpty()) {
            itemRepo.deleteAll(oldItems);
        }

        for (PharmacyPurchaseDTO.Item row : dto.getItems()) {
            PharmacyPurchaseItem item = new PharmacyPurchaseItem();
            item.setPurchaseId(purchaseId);
            item.setMedicineId(row.getMedicineId());
            item.setMedicineName(row.getMedicineName());
            item.setBatchNo(row.getBatchNo());
            item.setExpiryDate(row.getExpiryDate());
            item.setQuantity(row.getQuantity());
            item.setFreeQuantity(row.getFreeQuantity());
            item.setPurchaseRate(row.getPurchaseRate());
            item.setMrp(row.getMrp());
            item.setGstPercent(row.getGstPercent());
            item.setDiscountPercent(row.getDiscountPercent());
            item.setHsnCode(row.getHsnCode());
            item.setAmount(row.getAmount());
            itemRepo.save(item);

            int receivedStock = (row.getQuantity() == null ? 0 : row.getQuantity())
                    + (row.getFreeQuantity() == null ? 0 : row.getFreeQuantity());
            Medicine medicine = resolveMedicineForRow(row, purchase, receivedStock);
            medicineRepo.save(medicine);
        }

        return purchase;
    }

    private void adjustStockForOldItems(List<PharmacyPurchaseItem> oldItems) {
        if (oldItems == null || oldItems.isEmpty()) {
            return;
        }

        for (PharmacyPurchaseItem oldItem : oldItems) {
            if (oldItem.getBatchNo() == null || oldItem.getBatchNo().trim().isEmpty()) {
                continue;
            }

            Medicine existingBatchMedicine = null;
            if (oldItem.getMedicineId() != null) {
                existingBatchMedicine = medicineRepo
                        .findByMedicineIdAndBatchNoIgnoreCase(oldItem.getMedicineId(), oldItem.getBatchNo())
                        .orElse(null);
            }
            if (existingBatchMedicine == null
                    && oldItem.getMedicineName() != null && !oldItem.getMedicineName().trim().isEmpty()) {
                existingBatchMedicine = medicineRepo
                        .findByMedicineNameAndBatchNoIgnoreCase(oldItem.getMedicineName(), oldItem.getBatchNo())
                        .orElse(null);
            }

            if (existingBatchMedicine != null) {
                int currentStock = existingBatchMedicine.getStockQuantity() == null
                        ? 0
                        : existingBatchMedicine.getStockQuantity();
                int reduction = (oldItem.getQuantity() == null ? 0 : oldItem.getQuantity())
                        + (oldItem.getFreeQuantity() == null ? 0 : oldItem.getFreeQuantity());
                existingBatchMedicine.setStockQuantity(Math.max(0, currentStock - reduction));
                medicineRepo.save(existingBatchMedicine);
            }
        }

        oldItems.clear();
    }
}