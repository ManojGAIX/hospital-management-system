package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.ProcedureMaster;
import com.hospital.repository.ProcedureMasterRepository;

@RestController
@RequestMapping("/api/procedures")
@CrossOrigin(origins = "http://localhost:5173")
public class ProcedureMasterController {

    @Autowired
    private ProcedureMasterRepository repo;

    @GetMapping
    public List<ProcedureMaster> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ProcedureMaster save(
            @RequestBody ProcedureMaster procedure) {

    	System.out.println("procedure......." + procedure);
        return repo.save(procedure);
    }
    
    @PutMapping("/{id}")
    public ProcedureMaster update(
            @PathVariable Long id,
            @RequestBody ProcedureMaster procedure) {

        ProcedureMaster existing =
                repo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Procedure Not Found"));

        existing.setProcedureName(
                procedure.getProcedureName());

        existing.setDepartment(
                procedure.getDepartment());

        existing.setCategory(
                procedure.getCategory());

        existing.setCharge(
                procedure.getCharge());

        existing.setStatus(
                procedure.getStatus());

        return repo.save(existing);
    }
    
    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id) {

        repo.deleteById(id);
    }
}
