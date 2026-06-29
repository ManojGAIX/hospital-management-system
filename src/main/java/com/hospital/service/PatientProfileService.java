package com.hospital.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.hospital.dto.PatientProfileDTO;
import com.hospital.dto.ProcedureBillDTO;
import com.hospital.model.Patient;
import com.hospital.model.ProcedureBill;
import com.hospital.repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientProfileService {

    private final PatientRepository patientRepo;

    private final PatientVisitRepository visitRepo;

    private final PharmacySaleRepository pharmacyRepo;

    private final ProcedureBillRepository procedureRepo;

    private final InvoiceRepository invoiceRepo;
    
    private final PrescriptionRepository prescRepo;
    
    private final LabTestRepository labRepo;
    
    private final ProcedureBillRepository procedureBillRepository;
    
    private final ProcedureBillItemRepository procedureBillItemRepository;

    public PatientProfileDTO getProfile(Long patientId) {

        Patient patient =
                patientRepo.findById(patientId)
                        .orElseThrow();

        PatientProfileDTO dto =
                new PatientProfileDTO();

        dto.setPatient(patient);

        dto.setVisits(
                visitRepo.findByPatientIdOrderByIdDesc(patientId));
        
        dto.setPrescriptions(
        		prescRepo.findByPatientIdOrderByIdDesc(patientId));
        
        dto.setLabTests(
        		labRepo.findByPatientIdOrderByIdDesc(patientId));

        dto.setPharmacySales(
                pharmacyRepo.findByPatientIdOrderByIdDesc(patientId));

//        dto.setProcedureBills(
//                procedureRepo.findByPatientIdOrderByIdDesc(patientId));

        dto.setInvoices(
                invoiceRepo.findByPatientIdOrderByIdDesc(patientId));
        
        
        List<ProcedureBill> bills = procedureBillRepository.findByPatientIdOrderByIdDesc(patientId);

        List<ProcedureBillDTO> procedureBillDtos = bills.stream()
                .map(bill -> {

                    ProcedureBillDTO procDto = new ProcedureBillDTO();

                    procDto.setId(bill.getId());
                    procDto.setPatientId(bill.getPatientId());
                    procDto.setVisitId(bill.getVisitId());
                    procDto.setPatientName(bill.getPatientName());
                    procDto.setMobile(bill.getMobile());
                    procDto.setSubtotal(bill.getSubtotal());
                    procDto.setDiscount(bill.getDiscount());
                    procDto.setFinalAmount(bill.getFinalAmount());

                    procDto.setItems(
                            procedureBillItemRepository.findByBillId(bill.getId())
                                    .stream()
                                    .map(item -> {

                                        ProcedureBillDTO.Item dtoItem =
                                                new ProcedureBillDTO.Item();

                                        dtoItem.setProcedureName(item.getProcedureName());
                                        dtoItem.setQuantity(item.getQuantity());
                                        dtoItem.setUnitPrice(item.getUnitPrice());
                                        dtoItem.setAmount(item.getAmount());

                                        return dtoItem;
                                    })
                                    .toList()
                    );

                    return procDto;
                })
                .toList();

        dto.setProcedureBills(procedureBillDtos);

        // ==========================================
        // COUNTS
        // ==========================================

        dto.setVisitCount(
                (long) dto.getVisits().size());

        dto.setPharmacyCount(
                (long) dto.getPharmacySales().size());

        dto.setProcedureCount(
                (long) dto.getProcedureBills().size());

        dto.setInvoiceCount(
                (long) dto.getInvoices().size());

        // ==========================================
        // REVENUE CALCULATION
        // ADD HERE
        // ==========================================

        double pharmacyRevenue =
                dto.getPharmacySales()
                        .stream()
                        .mapToDouble(
                                sale -> sale.getFinalAmount() == null
                                        ? 0
                                        : sale.getFinalAmount())
                        .sum();

        double procedureRevenue =
                dto.getProcedureBills()
                        .stream()
                        .mapToDouble(
                                bill -> bill.getFinalAmount() == null
                                        ? 0
                                        : bill.getFinalAmount())
                        .sum();

        double invoiceRevenue =
                dto.getInvoices()
                        .stream()
                        .mapToDouble(
                                invoice -> invoice.getTotalAmount() == null
                                        ? 0
                                        : invoice.getTotalAmount())
                        .sum();

        dto.setTotalRevenue(
                pharmacyRevenue
                        + procedureRevenue
                        + invoiceRevenue);

        // ==========================================
        // RETURN DTO
        // ==========================================

        return dto;
    }
}