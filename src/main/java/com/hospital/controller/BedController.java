package com.hospital.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Bed;
import com.hospital.model.BedAssignment;
import com.hospital.model.PatientVisit;
import com.hospital.repository.BedAssignmentRepository;
import com.hospital.repository.BedRepository;
import com.hospital.repository.PatientVisitRepository;
import com.hospital.service.BedService;
import com.hospital.service.PatientVisitService;

@RestController
@RequestMapping("/api/beds")
@CrossOrigin(origins = "http://localhost:5173")
public class BedController {
    @Autowired private BedRepository bedRepo;
    @Autowired private BedAssignmentRepository assignRepo;
    @Autowired private BedService bedService;
    @Autowired
    private PatientVisitRepository patientVisitRepo;
    @Autowired private PatientVisitService visitService;

    @GetMapping
    public List<Bed> getAllBeds() {

        List<Bed> beds = bedRepo.findAll();

        for (Bed bed : beds) {

            // GET ACTIVE ASSIGNMENT FOR BED
            BedAssignment assignment =
                    assignRepo.findTopByBedIdOrderByIdDesc(
                            bed.getId()
                    );

            // IF OCCUPIED ADD DETAILS
            if (assignment != null &&
                    "OCCUPIED".equalsIgnoreCase(bed.getStatus())) {

                bed.setPatientName(
                        assignment.getPatientName()
                );

                bed.setPatientId(
                        assignment.getPatientId()
                );

                bed.setVisitNumber(
                        assignment.getVisitNumber()
                );

                bed.setAdmissionDate(
                        assignment.getAdmissionDate()
                );
            }
        }

        return beds;
    }

    @PostMapping("/assign")
    public ResponseEntity<?> assignBed(
            @RequestBody BedAssignment assignment
    ) {

        // =====================================
        // FETCH VISIT
        // =====================================

        PatientVisit visit =
                patientVisitRepo
                .findById(assignment.getVisitId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Visit not found"
                        ));
        
        // Close OP Visit
        visit.setStatus("CLOSED");
        patientVisitRepo.save(visit);
        
        // =====================================
        // Create IP Visit
        // =====================================
        
        PatientVisit ipVisit = new PatientVisit();	

        ipVisit.setPatientId(visit.getPatientId());

        ipVisit.setPatientName(visit.getPatientName());
        
        ipVisit.setMobile(visit.getMobile());

        ipVisit.setDoctorName(visit.getDoctorName());

        ipVisit.setVisitDate(LocalDate.now());

        ipVisit.setVisitType("IP");

        ipVisit.setStatus("ACTIVE");

        ipVisit.setVisitNumber(
                visitService.generateIPVisitNumber(
                        visit.getPatientId()
                )
        );

        //patientVisitRepo.save(ipVisit);
        
        PatientVisit savedIpVisit = patientVisitRepo.saveAndFlush(ipVisit);

        // =====================================
        // AUTO SET VALUES
        // =====================================

        assignment.setPatientId(
                visit.getPatientId()
        );
        
        assignment.setVisitId(
        		savedIpVisit.getId()
        );

        assignment.setVisitNumber(
        		savedIpVisit.getVisitNumber()
        );

        assignment.setPatientName(
                visit.getPatientName()
        );

        // =====================================
        // SAVE ASSIGNMENT
        // =====================================

        assignRepo.save(assignment);

        // =====================================
        // UPDATE BED STATUS
        // =====================================

        Bed bed = bedRepo
                .findById(assignment.getBedId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Bed not found"
                        ));

        bed.setStatus("OCCUPIED");

        bedRepo.save(bed);

        return ResponseEntity.ok(
                "Bed assigned successfully"
        );
    }
    
    @PostMapping
    public Bed addBed(@RequestBody Bed bed) {
        // Default status to VACANT for all new beds
        if (bed.getStatus() == null) {
            bed.setStatus("VACANT");
        }
        return bedRepo.save(bed);
    }

    @PostMapping("/discharge/{bedId}")
    public ResponseEntity<?> discharge(@PathVariable Long bedId) {
        // USE THE SERVICE instead of the repo to trigger the calculation & status change
        Double billAmount = bedService.dischargePatient(bedId);
        return ResponseEntity.ok("Patient discharged. Total Bill: ₹" + billAmount);
    }

    @GetMapping("/discharged")
    public List<Map<String, Object>> getDischargedPatients() {
        List<BedAssignment> assignments = assignRepo.findByDischargeDateIsNotNullOrderByIdDesc();
        List<Map<String, Object>> result = new ArrayList<>();

        for (BedAssignment ba : assignments) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", ba.getId());
            row.put("patientId", ba.getPatientId());
            row.put("patientName", ba.getPatientName());
            row.put("visitId", ba.getVisitId());
            row.put("visitNumber", ba.getVisitNumber());
            row.put("admissionNumber", ba.getVisitNumber());
            row.put("bedId", ba.getBedId());
            row.put("admissionDate", ba.getAdmissionDate());
            row.put("dischargeDate", ba.getDischargeDate());
            row.put("dischargeStatus", "DISCHARGED");

            if (ba.getVisitId() != null) {
                patientVisitRepo.findById(ba.getVisitId()).ifPresent(v -> {
                    row.put("doctorName", v.getDoctorName());
                });
            }
            if (ba.getBedId() != null) {
                bedRepo.findById(ba.getBedId()).ifPresent(b -> {
                    row.put("bedNumber", b.getBedNumber());
                    row.put("roomType", b.getRoomType());
                });
            }
            result.add(row);
        }
        return result;
    }

}

