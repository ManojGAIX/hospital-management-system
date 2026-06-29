package com.hospital.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.LabParameterResultDTO;
import com.hospital.dto.LabResultEntryDTO;
import com.hospital.model.LabParameterMaster;
import com.hospital.model.LabResult;
import com.hospital.model.LabResultDetail;
import com.hospital.model.LabTest;
import com.hospital.model.PatientVisit;
import com.hospital.repository.LabParameterMasterRepository;
import com.hospital.repository.LabResultDetailRepository;
import com.hospital.repository.LabResultRepository;
import com.hospital.repository.LabTestRepository;
import com.hospital.repository.PatientVisitRepository;
import com.hospital.service.LabTestService;

@RestController
@RequestMapping("/api/labtests")
@CrossOrigin(origins = "http://localhost:5173")
public class LabTestController {

    @Autowired
    private LabTestRepository repo;
    
    @Autowired
    private PatientVisitRepository patientVisitRepo;
    
    @Autowired LabTestService labService;
    
    @Autowired LabTestRepository labResultRepository;
    
    @Autowired LabResultRepository resultRepo;

    @Autowired
    private LabParameterMasterRepository parameterRepo;

    @Autowired
    private LabResultDetailRepository detailRepo;
    
    @GetMapping
    public List<LabTest> getAllTests() {		
        return repo.findAll();
    }

    @PostMapping
    public LabTest createTest(
            @RequestBody LabTest test
    ) {

        // =====================================
        // FETCH VISIT
        // =====================================

        PatientVisit visit =
                patientVisitRepo
                .findById(test.getVisitId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Visit not found"
                        ));

        // =====================================
        // AUTO SET VALUES
        // =====================================

        test.setPatientId(
                visit.getPatientId()
        );

        test.setVisitNumber(
                visit.getVisitNumber()
        );

        test.setPatientName(
                visit.getPatientName()
        );

        return repo.save(test);
    }
    
    @PostMapping("/results")
    public ResponseEntity<?> saveResults(
            @RequestBody LabResultEntryDTO dto) {

        labService.saveLabResult(dto);

        return ResponseEntity.ok(
                "Results Saved Successfully"
        );
    }
    
    @GetMapping("/{labTestId}/results")
    public List<LabResultDetail> getResults(
            @PathVariable Long labTestId) {

        return detailRepo.findByLabTestId(
                labTestId
        );
    }
   
    
    @GetMapping("/patient/{patientId}")
    public List<LabTest> getPatientTests(
            @PathVariable Long patientId) {

        return repo.findByPatientIdOrderByIdDesc(
                patientId
        );
    }
    
    @GetMapping("/{labTestId}/parameters")
    public List<LabParameterResultDTO> getParameters(
            @PathVariable Long labTestId,
            @RequestParam String testName) {

        return labService.getParametersWithResults(
                labTestId,
                testName
        );
    }
    
    @DeleteMapping("/{id}")
    public void deleteTest(
            @PathVariable Long id
    ) {
        repo.deleteById(id);
    }
}