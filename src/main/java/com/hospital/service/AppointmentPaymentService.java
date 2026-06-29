package com.hospital.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.hospital.model.AppointmentPayment;
import com.hospital.repository.AppointmentPaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentPaymentService {

    private final AppointmentPaymentRepository repository;

    public AppointmentPayment save(
            Long appointmentId,
            Long patientId,
            String chargeName,
            Double amount) {

        AppointmentPayment payment =
                new AppointmentPayment();

        payment.setAppointmentId(appointmentId);
        payment.setPatientId(patientId);
        payment.setChargeName(chargeName);
        payment.setAmount(amount);
        payment.setPaymentStatus("PAID");
        payment.setPaymentDate(LocalDateTime.now());

        return repository.save(payment);
    }
}
