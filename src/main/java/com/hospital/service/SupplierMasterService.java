package com.hospital.service;

import com.hospital.model.SupplierMaster;
import com.hospital.repository.SupplierMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierMasterService {

    @Autowired
    private SupplierMasterRepository repo;

    public SupplierMaster save(
            SupplierMaster supplier
    ) {
        return repo.save(supplier);
    }

    public List<SupplierMaster> getAll() {
        return repo.findAll();
    }

    public SupplierMaster getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public SupplierMaster update(
            Long id,
            SupplierMaster supplier
    ) {

        supplier.setId(id);

        return repo.save(supplier);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}