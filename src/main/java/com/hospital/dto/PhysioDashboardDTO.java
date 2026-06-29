package com.hospital.dto;

import lombok.Data;

@Data
public class PhysioDashboardDTO {

    private long todaySessions;

    private long completedSessions;

    private long pendingSessions;

    private double revenue;
}
