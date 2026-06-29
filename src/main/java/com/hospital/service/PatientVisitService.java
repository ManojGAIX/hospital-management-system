package com.hospital.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.PatientVisit;
import com.hospital.repository.PatientVisitRepository;

@Service	
public class PatientVisitService {
	
	
	@Autowired private PatientVisitRepository patientVisitRepository;

	// In your VisitService
	public String generateVisitNumber(Long patientId) {
	    // Look for the last visit specifically for THIS patient
	    Optional<PatientVisit> lastVisit = 
	            patientVisitRepository.findTopByPatientIdOrderByIdDesc(patientId);

	    if (lastVisit.isPresent()) {
	        String lastNumber = lastVisit.get().getVisitNumber();
	        // Remove "OP" prefix and increment
	        int num = Integer.parseInt(lastNumber.replace("OP", ""));
	        return String.format("OP%03d", num + 1);
	    }

	    // First visit for this specific patient
	    return "OP001";
	}
	
	// In your IP VisitService
	public String generateIPVisitNumber(Long patientId) {

	    Optional<PatientVisit> lastVisit =
	            patientVisitRepository.findTopByPatientIdOrderByIdDesc(patientId);

	    if (lastVisit.isPresent()) {

	        String lastNumber = lastVisit.get().getVisitNumber();

	        if (lastNumber != null && lastNumber.startsWith("IP")) {

	            int num = Integer.parseInt(lastNumber.substring(2));

	            return String.format("IP%03d", num + 1);
	        }
	    }

	    return "IP001";
	}

}
