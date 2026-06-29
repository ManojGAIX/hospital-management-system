package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Bed;

public interface BedRepository extends JpaRepository<Bed, Long>{

}
