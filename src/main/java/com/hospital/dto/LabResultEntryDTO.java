package com.hospital.dto;

import lombok.Data;
import java.util.List;

@Data
public class LabResultEntryDTO {

    private Long labTestId;

    private List<ResultItem> results;

    @Data
    public static class ResultItem {

        private String parameterName;

        private String resultValue;

        private String unit;

        private String normalRange;
    }
}