package com.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserDTO {

    private Long id;

    private String username;

    private String password;

    private String role;

    private String status;

    private String createdBy;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    private LocalDateTime lastLogin;

    private List<Long> privilegeIds;
}