package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.model.AppointmentPayment;

@Repository
public interface AppointmentPaymentRepository
        extends JpaRepository<AppointmentPayment, Long> {
	
	List<AppointmentPayment>
    findByAppointmentId(Long appointmentId);
}
