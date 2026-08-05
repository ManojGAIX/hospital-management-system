package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Medicine;
import com.hospital.repository.MedicineRepository;
import com.hospital.service.MedicineService;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin(origins = "http://localhost:5173")
public class MedicineController {

	// Pharmacy Store
	
    @Autowired
    private MedicineRepository repo;
    
    @Autowired
    private MedicineService medicineService;

    @GetMapping
    public List<Medicine> getAllMedicines() {
        return repo.findAll();
    }

    @PostMapping
    public Medicine createMedicine(@RequestBody Medicine medicine) {
        if (medicine.getItemCode() == null || medicine.getItemCode().trim().isEmpty()) {
            medicine.setItemCode(medicineService.generateItemCode(medicine.getMedicineName(), medicine.getBatchNo()));
        }
        return repo.save(medicine);
    }

    @PutMapping("/{id}")
    public Medicine updateMedicine(@PathVariable Long id, @RequestBody Medicine medicine) {
        medicine.setId(id);
        if (medicine.getItemCode() == null || medicine.getItemCode().trim().isEmpty()) {
            medicine.setItemCode(medicineService.generateItemCode(medicine.getMedicineName(), medicine.getBatchNo()));
        }
        return repo.save(medicine);
    }

    @DeleteMapping("/{id}")
    public void deleteMedicine(@PathVariable Long id) {
        repo.deleteById(id);
    }
    
    @GetMapping("/low-stock")
    public List<Medicine> getLowStockMedicines() {

        return medicineService.getLowStockMedicines();
    }
}
