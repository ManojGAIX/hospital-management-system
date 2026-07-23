package com.hospital.dto;

import lombok.Data;

@Data
public class PrivilegeDTO {

    private Long id;

    private String module;

    private String permissionName;

    private String permissionCode;

    private String pageLink;

    private Integer displayOrder;

    private Boolean active;
}