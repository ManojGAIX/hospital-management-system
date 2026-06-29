package com.hospital.service;

import com.hospital.dto.LabParameterResultDTO;
import com.hospital.dto.LabResultEntryDTO;
import com.hospital.dto.PatientDTO;
import com.hospital.model.LabParameterMaster;
import com.hospital.model.LabResultDetail;
import com.hospital.model.LabTest;
import com.hospital.model.Patient;
import com.hospital.repository.LabParameterMasterRepository;
import com.hospital.repository.LabResultDetailRepository;
import com.hospital.repository.LabTestRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LabTestService {

    @Autowired
    private LabResultDetailRepository resultRepo;

    @Autowired
    private LabTestRepository testRepo;

    @Autowired
    private LabParameterMasterRepository parameterRepo;
    

    public void saveLabResult(
            LabResultEntryDTO dto) {

        LabTest test =
                testRepo.findById(dto.getLabTestId())
                        .orElseThrow();

        resultRepo.deleteAll(
                resultRepo.findByLabTestId(
                        dto.getLabTestId()
                )
        );

        dto.getResults().forEach(r -> {

            LabResultDetail result =
                    new LabResultDetail();

            result.setLabTestId(dto.getLabTestId());

            result.setParameterName(
                    r.getParameterName()
            );

            result.setResultValue(
                    r.getResultValue()
            );

            result.setUnit(
                    r.getUnit()
            );

            result.setNormalRange(
                    r.getNormalRange()
            );

            resultRepo.save(result);
        });

        test.setResult("COMPLETED");

        testRepo.save(test);
    }
    
    public List<LabParameterResultDTO> getParametersWithResults(
            Long labTestId,
            String testName) {

        List<LabParameterMaster> params =
                parameterRepo.findByTestName(testName);

        List<LabResultDetail> results =
                resultRepo.findByLabTestId(labTestId);

        Map<String, String> resultMap =
                results.stream()
                        .collect(Collectors.toMap(
                                LabResultDetail::getParameterName,
                                LabResultDetail::getResultValue,
                                (a, b) -> a
                        ));

        return params.stream()
                .map(p -> {

                    LabParameterResultDTO dto =
                            new LabParameterResultDTO();

                    dto.setId(p.getId());
                    dto.setTestName(p.getTestName());
                    dto.setParameterName(p.getParameterName());
                    dto.setUnit(p.getUnit());
                    dto.setNormalRange(p.getNormalRange());
                    dto.setRemarks(p.getRemarks());

                    dto.setResultValue(
                            resultMap.getOrDefault(
                                    p.getParameterName(),
                                    ""
                            )
                    );

                    return dto;
                })
                .toList();
    }
    
   
}