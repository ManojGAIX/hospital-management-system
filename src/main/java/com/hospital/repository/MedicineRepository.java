package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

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

    @Query("""
           SELECT m
           FROM Medicine m
           WHERE LOWER(TRIM(COALESCE(m.barcode, ''))) = LOWER(TRIM(:barcode))
           """)
    List<Medicine> findAllByBarcodeValueIgnoreCase(@Param("barcode") String barcode);

    @Query("""
           SELECT m
           FROM Medicine m
           WHERE LOWER(TRIM(COALESCE(m.medicineName, ''))) = LOWER(TRIM(:medicineName))
             AND LOWER(TRIM(COALESCE(m.manufacturer, ''))) = LOWER(TRIM(:manufacturer))
           """)
    List<Medicine> findAllByMedicineNameAndManufacturerIgnoreCase(
            @Param("medicineName") String medicineName,
            @Param("manufacturer") String manufacturer);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT m FROM Medicine m WHERE m.id = :medicineId")
    Optional<Medicine> findByIdForUpdate(@Param("medicineId") Long medicineId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT m
           FROM Medicine m
           WHERE LOWER(TRIM(COALESCE(m.medicineName, ''))) = LOWER(TRIM(:medicineName))
             AND LOWER(TRIM(COALESCE(m.batchNo, ''))) = LOWER(TRIM(:batchNo))
           """)
    List<Medicine> findAllByMedicineNameAndBatchNoForUpdate(
            @Param("medicineName") String medicineName,
            @Param("batchNo") String batchNo);

    @Query("""
           SELECT m
           FROM Medicine m
           WHERE LOWER(TRIM(m.medicineName)) = LOWER(TRIM(:medicineName))
             AND (
               :batchNo IS NULL
               OR LOWER(TRIM(COALESCE(m.batchNo, ''))) = LOWER(TRIM(:batchNo))
             )
           """)
    Optional<Medicine> findByMedicineNameAndBatchNoIgnoreCase(
            @Param("medicineName") String medicineName,
            @Param("batchNo") String batchNo);

    @Query("""
           SELECT m
           FROM Medicine m
           WHERE m.id = :medicineId
             AND LOWER(TRIM(COALESCE(m.batchNo, ''))) = LOWER(TRIM(:batchNo))
           """)
    Optional<Medicine> findByMedicineIdAndBatchNoIgnoreCase(
            @Param("medicineId") Long medicineId,
            @Param("batchNo") String batchNo);
    
                @Query("""
                                         SELECT m
                                         FROM Medicine m
                                         WHERE LOWER(TRIM(COALESCE(m.itemCode, ''))) = LOWER(TRIM(:itemCode))
                                                 AND (
                                                         :batchNo IS NULL
                                                         OR LOWER(TRIM(COALESCE(m.batchNo, ''))) = LOWER(TRIM(:batchNo))
                                                 )
                                         """)
                Optional<Medicine> findByItemCodeAndBatchNoIgnoreCase(
                                                @Param("itemCode") String itemCode,
                                                @Param("batchNo") String batchNo);

                    @Query("""
                            SELECT m
                            FROM Medicine m
                            WHERE LOWER(TRIM(COALESCE(m.batchNo, ''))) = LOWER(TRIM(:batchNo))
                            """)
                    java.util.List<Medicine> findByBatchNoIgnoreCase(@Param("batchNo") String batchNo);
    
    List<Medicine> findByStockQuantityLessThanEqual(Integer stock);
    
    @Query("""
    	    SELECT m FROM Medicine m
    	    WHERE m.stockQuantity <= COALESCE(m.minimumStockLevel, 10)
    	""")
    	List<Medicine> findLowStockMedicines();

}