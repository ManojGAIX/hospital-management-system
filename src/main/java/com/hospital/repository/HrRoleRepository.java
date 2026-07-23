package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrRole;

public interface HrRoleRepository extends JpaRepository<HrRole, Long> {}
