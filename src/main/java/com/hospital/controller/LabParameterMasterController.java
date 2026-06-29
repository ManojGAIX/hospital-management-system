package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.LabParameterMaster;
import com.hospital.repository.LabParameterMasterRepository;

@RestController
@RequestMapping("/api/lab-parameter-master")
@CrossOrigin(origins = "http://localhost:5173")
public class LabParameterMasterController {

    @Autowired
    private LabParameterMasterRepository repo;

    @GetMapping("/test/{testName}")
    public List<LabParameterMaster> getByTestName(
            @PathVariable String testName) {

        return repo.findByTestName(testName);
    }
}
