package com.hospital.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.HrLeaveRequest;

public interface HrLeaveRequestRepository extends JpaRepository<HrLeaveRequest, Long> {
    Optional<HrLeaveRequest> findByRequestNo(String requestNo);
}
