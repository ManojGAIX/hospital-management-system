package com.hospital.config;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DefaultPrivilege {

    private String module;
    private String permissionName;
    private String permissionCode;
    private String pageLink;
    private Integer displayOrder;
}