package com.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.CurrentStockDTO;
import com.hospital.model.PharmacyPurchaseItem;
import com.hospital.model.Medicine;
import com.hospital.repository.PharmacyPurchaseItemRepository;
import com.hospital.repository.MedicineRepository;

@Service
public class StockService {

    @Autowired
    private PharmacyPurchaseItemRepository purchaseRepo;

    @Autowired
    private MedicineRepository medicineRepo;

    public List<CurrentStockDTO> getCurrentStock() {

        List<CurrentStockDTO> list =
                new ArrayList<>();

        List<PharmacyPurchaseItem> items =
                purchaseRepo.findAll();

        for (PharmacyPurchaseItem item : items) {

            CurrentStockDTO dto =
                    new CurrentStockDTO();

            dto.setMedicineId(
                    item.getMedicineId());

            dto.setMedicineName(
                    item.getMedicineName());

            dto.setBatchNo(
                    item.getBatchNo());

            dto.setExpiryDate(
                    item.getExpiryDate().toString());

            int stock =
                    item.getQuantity()
                    + item.getFreeQuantity();

            dto.setStockQty(stock);

            dto.setPurchaseRate(
                    item.getPurchaseRate());

            dto.setMrp(
                    item.getMrp());

            dto.setStockValue(
                    stock *
                    item.getPurchaseRate());

            // Retrieve Medicine to get itemCode and actual gstPercent
            if (item.getMedicineId() != null) {
                medicineRepo.findById(item.getMedicineId()).ifPresent(med -> {
                    dto.setItemCode(med.getItemCode());
                    dto.setGstPercent(med.getGstPercent());
                });
            }

            list.add(dto);
        }

        return list;
    }
}