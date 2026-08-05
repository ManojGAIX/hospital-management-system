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

	/**
	 * Generate a stable item code from medicine name and batch.
	 * Format: ITM-<ALPHANUM_UPPER_TRIMMED> (fallback ITM-MED)
	 * If a collision exists for same batch, append a short timestamp suffix.
	 */
	public String generateItemCode(String medicineName, String batchNo) {
		String name = (medicineName == null) ? "" : medicineName.replaceAll("[^A-Za-z0-9]", "").toUpperCase();
		String batch = (batchNo == null) ? "" : batchNo.replaceAll("[^A-Za-z0-9]", "").toUpperCase();

		String base = (name + batch);
		if (base.length() > 18) base = base.substring(0, 18);
		base = base.isEmpty() ? "MED" : base;

		String code = "ITM-" + base;

		// check for existing collision for same batch
		try {
			java.util.Optional<Medicine> exists = medicineRepo.findByItemCodeAndBatchNoIgnoreCase(code, batchNo);
			if (exists != null && exists.isPresent()) {
				String suffix = String.valueOf(System.currentTimeMillis() % 10000);
				code = code + suffix;
			}
		} catch (Exception ex) {
			// ignore repository problems and return code as-is
		}

		return code;
	}

}
	