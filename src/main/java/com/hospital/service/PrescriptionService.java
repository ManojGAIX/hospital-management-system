package com.hospital.service;

import java.util.List;

import com.hospital.dto.PrescriptionDTO;
import com.hospital.model.Prescription;

public interface PrescriptionService {

    Prescription save(PrescriptionDTO dto);

    List<Prescription> getAll();
}