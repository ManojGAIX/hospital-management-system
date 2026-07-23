package com.hospital.service;

import com.hospital.dto.PrivilegeDTO;

import java.util.List;

public interface PrivilegeService {

    List<PrivilegeDTO> getAllPrivileges();

    PrivilegeDTO getPrivilege(Long id);

    PrivilegeDTO savePrivilege(PrivilegeDTO dto);

    PrivilegeDTO updatePrivilege(Long id, PrivilegeDTO dto);

    void deletePrivilege(Long id);

}