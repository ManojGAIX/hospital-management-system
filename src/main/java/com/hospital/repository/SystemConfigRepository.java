package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.SystemConfig;

public interface SystemConfigRepository extends JpaRepository<SystemConfig, String>{

	List<SystemConfig> findByCategory(String category);
	
	Optional<SystemConfig> findByConfigKey(String configKey);
	
	List<SystemConfig> findByConfigKeyStartingWith(String physio);
	
	
}
