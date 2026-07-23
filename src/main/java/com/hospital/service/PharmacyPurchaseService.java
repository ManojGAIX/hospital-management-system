package com.hospital.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

            Medicine medicine =
                    medicineRepo.findById(
                            row.getMedicineId())
                    .orElseThrow();

            int currentStock =
                    medicine.getStockQuantity() == null
                    ? 0
                    : medicine.getStockQuantity();

            int receivedStock =
                    (row.getQuantity() == null ? 0
                            : row.getQuantity())
                    +
                    (row.getFreeQuantity() == null ? 0
                            : row.getFreeQuantity());

            medicine.setStockQuantity(
                    currentStock
                            + receivedStock);

            if (row.getBatchNo() != null) {
                medicine.setBatchNo(row.getBatchNo());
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

            medicineRepo.save(medicine);
        }

        return purchase;
    }
}