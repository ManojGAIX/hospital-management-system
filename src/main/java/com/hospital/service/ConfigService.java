package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.SystemConfig;
import com.hospital.repository.SystemConfigRepository;

@Service
public class ConfigService {
    @Autowired private SystemConfigRepository configRepo;

    public Double getConsultationFee() {
        return configRepo.findById("CONSULTATION_FEE")
                .map(config -> Double.parseDouble(config.getConfigValue()))
                .orElse(500.0); // Fallback default value
    }
    
    public List<SystemConfig> getConfigsByCategory(String category) {
        return configRepo.findByCategory(category);
    }
    
//    public Double getAdmissionFee() {
//
//        return configRepo.findByConfigKey("ADMISSION_FEE")
//                .map(c -> Double.parseDouble(c.getConfigValue()))
//                .orElse(0.0);
//    }
    
    public Double getConfigAmount(String key) {

        return configRepo
                .findByConfigKey(key)
                .map(config -> Double.parseDouble(config.getConfigValue()))
                .orElse(0.0);
    }
}
