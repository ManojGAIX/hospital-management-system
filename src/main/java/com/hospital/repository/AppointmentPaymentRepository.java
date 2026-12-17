package com.hospital.repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospital.model.AppointmentPayment;

@Repository
public interface AppointmentPaymentRepository
        extends JpaRepository<AppointmentPayment, Long> {
	
	List<AppointmentPayment>
    findByAppointmentId(Long appointmentId);

	List<AppointmentPayment> findByAppointmentIdIn(Collection<Long> appointmentIds);

	@Query("""
	        SELECT p FROM AppointmentPayment p
	        WHERE (:from IS NULL OR p.paymentDate >= :from)
	          AND (:to   IS NULL OR p.paymentDate <= :to)
	        """)
	List<AppointmentPayment> findReportPayments(
	        @Param("from") LocalDateTime from,
	        @Param("to") LocalDateTime to);
}
