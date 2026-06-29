package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Privilege;

public interface PrivilegeRepository
        extends JpaRepository<Privilege, Long> {
}