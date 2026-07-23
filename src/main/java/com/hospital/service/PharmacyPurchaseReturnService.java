package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.PharmacyPurchaseReturnDTO;
import com.hospital.model.PharmacyPurchaseReturn;
import com.hospital.model.PharmacyPurchaseReturnItem;
import com.hospital.repository.PharmacyPurchaseReturnItemRepository;
import com.hospital.repository.PharmacyPurchaseReturnRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class PharmacyPurchaseReturnService {

    @Autowired
    private PharmacyPurchaseReturnRepository returnRepo;

    @Autowired
    private PharmacyPurchaseReturnItemRepository itemRepo;

    @Transactional
    public void saveReturn(
            PharmacyPurchaseReturnDTO dto) {

        PharmacyPurchaseReturn pr =
                new PharmacyPurchaseReturn();

        pr.setReturnNumber(dto.getReturnNumber());
        pr.setReturnDate(dto.getReturnDate());

        pr.setSupplierId(dto.getSupplierId());
        pr.setSupplierName(dto.getSupplierName());

        pr.setGrnNumber(dto.getGrnNumber());

        pr.setTotalAmount(dto.getTotalAmount());

        pr.setRemarks(dto.getRemarks());

        pr = returnRepo.save(pr);

        for (PharmacyPurchaseReturnDTO.Item item
                : dto.getItems()) {

            PharmacyPurchaseReturnItem i =
                    new PharmacyPurchaseReturnItem();

            i.setPurchaseReturnId(pr.getId());

            i.setMedicineId(item.getMedicineId());

            i.setMedicineName(item.getMedicineName());

            i.setBatchNo(item.getBatchNo());

            i.setReturnQty(item.getReturnQty());

            i.setPurchaseRate(item.getPurchaseRate());

            i.setAmount(item.getAmount());

            itemRepo.save(i);

            /*
             * Next:
             * Reduce Stock
             * Add Ledger Entry
             */
        }
    }

    public List<PharmacyPurchaseReturn> getAll() {
        return returnRepo.findAll();
    }

    public List<PharmacyPurchaseReturnItem> getItems(Long purchaseReturnId) {
        return itemRepo.findByPurchaseReturnId(purchaseReturnId);
    }

    @Transactional
    public void updateReturn(Long id, PharmacyPurchaseReturnDTO dto) {
        PharmacyPurchaseReturn pr = returnRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Return not found"));

        pr.setReturnNumber(dto.getReturnNumber());
        pr.setReturnDate(dto.getReturnDate());
        pr.setSupplierId(dto.getSupplierId());
        pr.setSupplierName(dto.getSupplierName());
        pr.setGrnNumber(dto.getGrnNumber());
        pr.setTotalAmount(dto.getTotalAmount());
        pr.setRemarks(dto.getRemarks());
        returnRepo.save(pr);

        // Delete existing items
        itemRepo.deleteByPurchaseReturnId(id);

        // Insert new items
        for (PharmacyPurchaseReturnDTO.Item item : dto.getItems()) {
            PharmacyPurchaseReturnItem i = new PharmacyPurchaseReturnItem();
            i.setPurchaseReturnId(id);
            i.setMedicineId(item.getMedicineId());
            i.setMedicineName(item.getMedicineName());
            i.setBatchNo(item.getBatchNo());
            i.setReturnQty(item.getReturnQty());
            i.setPurchaseRate(item.getPurchaseRate());
            i.setAmount(item.getAmount());
            itemRepo.save(i);
        }
    }

    @Transactional
    public void deleteReturn(Long id) {
        itemRepo.deleteByPurchaseReturnId(id);
        returnRepo.deleteById(id);
    }
}