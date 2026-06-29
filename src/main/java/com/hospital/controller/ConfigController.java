package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.SystemConfig;
import com.hospital.repository.SystemConfigRepository;
import com.hospital.service.ConfigService;

@RestController
@RequestMapping("/api/configs") 
@CrossOrigin(origins = "http://localhost:5173")
public class ConfigController {
    @Autowired private SystemConfigRepository configRepo;
    
    @Autowired private ConfigService service;

    @PostMapping("/save")
    public ResponseEntity<?> saveConfig(@RequestBody SystemConfig config) {
        configRepo.save(config); // This will update if configKey exists (JPA Save or Update)
        return ResponseEntity.ok("Configuration Updated");
    }
    
    @GetMapping
    public List<SystemConfig> getAllConfigs() {
        return configRepo.findAll();	
    }
    
    @DeleteMapping("/{key}")
    public ResponseEntity<?> deleteConfig(@PathVariable String key) {
        configRepo.deleteById(key);
        return ResponseEntity.ok("Deleted Successfully");
    }
    
    @GetMapping("/billing-charges")
    public List<SystemConfig> getBillingCharges() {

        return configRepo.findAll()
                .stream()
                .filter(c ->
                        c.getConfigKey().startsWith("CHARGE_") ||
                        c.getConfigKey().startsWith("DOCTOR_") ||
                        c.getConfigKey().startsWith("NURSING_"))
                .toList();
    }
    
    @GetMapping("/category/{category}")
    public List<SystemConfig> getByCategory(
            @PathVariable String category) {

        return service.getConfigsByCategory(category);
    }
    
    @GetMapping("/therapy-types")
    public List<SystemConfig> getTherapyTypes() {

        return configRepo
                .findByConfigKeyStartingWith("PHYSIO_");
    }

}

