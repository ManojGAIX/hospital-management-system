package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.Medicine;
import com.hospital.repository.MedicineRepository;

@Service
public class MedicineService {
	
	@Autowired private MedicineRepository medicineRepo;

	public List<Medicine> getLowStockMedicines() {
	    List<Medicine> list = medicineRepo.findLowStockMedicines();
	    // Debugging: Print results to the console
	    list.forEach(m -> System.out.println("Low Stock Found: " + m.getMedicineName() + 
	                 " | Stock: " + m.getStockQuantity() + 
	                 " | Min: " + m.getMinimumStockLevel()));
	    return list;
	}

}
	