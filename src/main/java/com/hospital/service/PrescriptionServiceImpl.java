package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.dto.PrescriptionDTO;
import com.hospital.dto.PrescriptionItemDTO;
import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionItem;
import com.hospital.repository.PrescriptionRepository;
import com.hospital.service.PrescriptionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl
        implements PrescriptionService {

    private final PrescriptionRepository repository;

    @Override
    public Prescription save(PrescriptionDTO dto) {

        Prescription prescription = new Prescription();

        prescription.setPatientId(dto.getPatientId());
        prescription.setVisitId(dto.getVisitId());
        prescription.setVisitNumber(dto.getVisitNumber());
        prescription.setPatientName(dto.getPatientName());
        prescription.setDoctorName(dto.getDoctorName());
        prescription.setNotes(dto.getNotes());
        prescription.setPrescriptionDate(dto.getPrescriptionDate());

        for (PrescriptionItemDTO itemDto : dto.getItems()) {

            PrescriptionItem item = new PrescriptionItem();

            item.setMedicineId(itemDto.getMedicineId());
            item.setMedicineName(itemDto.getMedicineName());
            item.setPrice(itemDto.getPrice());
            item.setQuantity(itemDto.getQuantity());
            item.setDosage(itemDto.getDosage());
            item.setDays(itemDto.getDays());
            item.setInstructions(itemDto.getInstructions());

            item.setMorning(itemDto.getMorning());
            item.setAfternoon(itemDto.getAfternoon());
            item.setNight(itemDto.getNight());

            item.setFoodInstruction(itemDto.getFoodInstruction());
            item.setRemarks(itemDto.getRemarks());

            item.setPrescription(prescription);

            prescription.getItems().add(item);
        }

        return repository.save(prescription);
    }

    @Override
    public List<Prescription> getAll() {
        return repository.findAll();
    }
}