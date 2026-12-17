package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospital.model.Appointment;

import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	
	List<Appointment> findByPatientIdOrderByIdDesc(
	        Long patientId);

	Optional<Appointment> findByIdempotencyKey(String idempotencyKey);

	Optional<Appointment> findFirstByPatientIdAndDoctorNameAndDateOrderByIdDesc(
	        Long patientId, String doctorName, String date);

	/**
	 * Report query for the Consultation/OPD report. The business date is the
	 * appointment date stored as an ISO-8601 string (e.g. 2026-08-10T16:50), so a
	 * lexical comparison is both correct and index-friendly for this format.
	 */
	@EntityGraph(attributePaths = "patient")
	@Query("""
	        SELECT a FROM Appointment a
	        WHERE (:from IS NULL OR a.date >= :from)
	          AND (:to   IS NULL OR a.date <= :to)
	          AND (:doctor            IS NULL OR LOWER(a.doctorName) = LOWER(:doctor))
	          AND (:visitType         IS NULL OR LOWER(COALESCE(a.visitType,'')) = LOWER(:visitType))
	          AND (:appointmentStatus IS NULL OR LOWER(COALESCE(a.status,''))   = LOWER(:appointmentStatus))
	        """)
	List<Appointment> findReportAppointments(
	        @Param("from") String from,
	        @Param("to") String to,
	        @Param("doctor") String doctor,
	        @Param("visitType") String visitType,
	        @Param("appointmentStatus") String appointmentStatus);
}
