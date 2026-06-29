package com.hospital.service;

import com.hospital.dto.ProcedureBillDTO;
import com.hospital.enums.PaymentMode;
import com.hospital.model.*;
import com.hospital.repository.*;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProcedureBillService {

    private final ProcedureBillRepository billRepo;

    private final ProcedureBillItemRepository itemRepo;

    public ProcedureBill saveBill(
            ProcedureBillDTO dto) {

        ProcedureBill bill = new ProcedureBill();

        bill.setPatientId(dto.getPatientId());

        bill.setVisitId(dto.getVisitId());

        bill.setPatientName(dto.getPatientName());

        bill.setMobile(dto.getMobile());

        bill.setSubtotal(dto.getSubtotal());

        bill.setDiscount(dto.getDiscount());

        bill.setFinalAmount(dto.getFinalAmount());

        bill.setBillDate(LocalDateTime.now());
        
        bill.setPaymentMode(
                PaymentMode.valueOf(
                        dto.getPaymentMode()));

        bill = billRepo.save(bill);

        bill.setBillNo(
                "PROC" +
                String.format("%05d",
                        bill.getId()));

        bill = billRepo.save(bill);

        for (ProcedureBillDTO.Item item
                : dto.getItems()) {

            ProcedureBillItem billItem =
                    new ProcedureBillItem();

            billItem.setBillId(
                    bill.getId());

            billItem.setProcedureName(
                    item.getProcedureName());

            billItem.setQuantity(
                    item.getQuantity());

            billItem.setUnitPrice(
                    item.getUnitPrice());

            billItem.setAmount(
                    item.getAmount());

            itemRepo.save(billItem);
        }

        return bill;
    }
}