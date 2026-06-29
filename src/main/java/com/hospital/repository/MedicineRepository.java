package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.Medicine;

public interface MedicineRepository
        extends JpaRepository<Medicine, Long> {

    @Query("""
           SELECT m
           FROM Medicine m
           WHERE LOWER(TRIM(m.medicineName))
           = LOWER(TRIM(:medicineName))
           """)
    Optional<Medicine> findMedicineByName(
            @Param("medicineName") String medicineName);
    
    List<Medicine> findByStockQuantityLessThanEqual(Integer stock);
    
    @Query("""
    	    SELECT m FROM Medicine m
    	    WHERE m.stockQuantity <= COALESCE(m.minimumStockLevel, 10)
    	""")
    	List<Medicine> findLowStockMedicines();

}