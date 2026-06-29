package com.hospital.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PhysioProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long physioSessionId;

    private String romProgress;

    private String painScore;

    private String remarks;

    private LocalDateTime recordedDate;
}
