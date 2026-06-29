package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.PharmacyPurchaseReturnDTO;
import com.hospital.model.PharmacyPurchaseReturn;
import com.hospital.model.PharmacyPurchaseReturnItem;
import com.hospital.repository.PharmacyPurchaseReturnItemRepository;
import com.hospital.repository.PharmacyPurchaseReturnRepository;

@Service
public class PharmacyPurchaseReturnService {

    @Autowired
    private PharmacyPurchaseReturnRepository returnRepo;

    @Autowired
    private PharmacyPurchaseReturnItemRepository itemRepo;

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
}