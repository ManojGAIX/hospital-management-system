package com.hospital.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.PhysioDashboardDTO;
import com.hospital.model.PatientVisit;
import com.hospital.model.PhysioSession;
import com.hospital.repository.PatientVisitRepository;
import com.hospital.repository.PhysioSessionRepository;

@Service
public class PhysioSessionService {

    @Autowired
    private PhysioSessionRepository repository;
    @Autowired PatientVisitRepository visitRepository;

    public List<PhysioSession> getAll() {
        return repository.findAll();
    }

    public PhysioSession save(PhysioSession session) {
    	Optional<PatientVisit> visit = visitRepository.findTopByPatientIdOrderByIdDesc(
    	        session.getPatientId());

    	session.setVisitId(visit.get().getId());
        return repository.save(session);
    }

    public PhysioSession update(Long id, PhysioSession session) {
        session.setId(id);
        return repository.save(session);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    

    public PhysioDashboardDTO getDashboard() {

        PhysioDashboardDTO dto = new PhysioDashboardDTO();

        LocalDate today = LocalDate.now();

        long todaySessions =
                repository.countTodaySessions(today);

        long completed =
                repository.countByStatus("COMPLETED");

        long pending =
                repository.countByStatus("PENDING");

        Double revenue =
                repository.getTotalRevenue();

        dto.setTodaySessions(todaySessions);
        dto.setCompletedSessions(completed);
        dto.setPendingSessions(pending);
        dto.setRevenue(revenue == null ? 0 : revenue);

        return dto;
    }
}