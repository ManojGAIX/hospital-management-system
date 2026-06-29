package com.hospital.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.Bed;
import com.hospital.model.BedAssignment;
import com.hospital.repository.BedAssignmentRepository;
import com.hospital.repository.BedRepository;

@Service
public class BedService {
    @Autowired private BedRepository bedRepo;
    @Autowired private BedAssignmentRepository assignRepo;

    public Double dischargePatient(Long bedId) {
        // 1. Find active assignment
        BedAssignment assignment = assignRepo.findByBedIdAndDischargeDateIsNull(bedId);
        Bed bed = bedRepo.findById(bedId).get();
        
        // 2. Calculate Days (Using Java 8 ChronoUnit for precision)
        LocalDate admit = assignment.getAdmissionDate();
        LocalDate today = LocalDate.now();
        long days = ChronoUnit.DAYS.between(admit, today);
        if (days == 0) days = 1; // Minimum 1-day charge

        // 3. Final Bill Calculation
        Double totalBill = days * bed.getPricePerDay();

        // 4. Update Records
        assignment.setDischargeDate(today);
        bed.setStatus("VACANT"); // Or set to "CLEANING"
        
        assignRepo.save(assignment);
        bedRepo.save(bed);
        
        return totalBill;
    }
    
    public Map<String, Object> prepareReceipt(Long bedId) {
        Object[] data = (Object[]) assignRepo.getActiveDischargeDetails(bedId);
        
        // Calculate Stay
        LocalDate admit = (LocalDate) data[3];
        long days = ChronoUnit.DAYS.between(admit, LocalDate.now());
        if (days == 0) days = 1;

        Map<String, Object> receipt = new HashMap<>();
        receipt.put("patientName", data[0]);
        receipt.put("bedNumber", data[1]);
        receipt.put("roomType", data[2]);
        receipt.put("daysStayed", days);
        receipt.put("totalAmount", days * (Double) data[4]);

        return receipt;
    }

}

