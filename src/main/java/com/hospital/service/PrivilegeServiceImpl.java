package com.hospital.service;

import com.hospital.dto.PrivilegeDTO;
import com.hospital.model.Privilege;
import com.hospital.repository.PrivilegeRepository;
import com.hospital.service.PrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrivilegeServiceImpl implements PrivilegeService {

    private final PrivilegeRepository privilegeRepository;

    // ==========================================
    // GET ALL
    // ==========================================
    @Override
    public List<PrivilegeDTO> getAllPrivileges() {

        return privilegeRepository
                .findByActiveTrueOrderByModuleAscDisplayOrderAsc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================
    // GET BY ID
    // ==========================================
    @Override
    public PrivilegeDTO getPrivilege(Long id) {

        Privilege privilege = privilegeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Privilege not found"));

        return convertToDTO(privilege);
    }

    // ==========================================
    // SAVE
    // ==========================================
    @Override
    public PrivilegeDTO savePrivilege(PrivilegeDTO dto) {

        Privilege privilege = convertToEntity(dto);

        privilege = privilegeRepository.save(privilege);

        return convertToDTO(privilege);
    }

    // ==========================================
    // UPDATE
    // ==========================================
    @Override
    public PrivilegeDTO updatePrivilege(Long id, PrivilegeDTO dto) {

        Privilege privilege = privilegeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Privilege not found"));

        privilege.setModule(dto.getModule());
        privilege.setPermissionName(dto.getPermissionName());
        privilege.setPermissionCode(dto.getPermissionCode());
        privilege.setPageLink(dto.getPageLink());
        privilege.setDisplayOrder(dto.getDisplayOrder());
        privilege.setActive(dto.getActive());

        privilege = privilegeRepository.save(privilege);

        return convertToDTO(privilege);
    }

    // ==========================================
    // DELETE
    // ==========================================
    @Override
    public void deletePrivilege(Long id) {

        privilegeRepository.deleteById(id);
    }

    // ==========================================
    // ENTITY -> DTO
    // ==========================================
    private PrivilegeDTO convertToDTO(Privilege privilege) {

        PrivilegeDTO dto = new PrivilegeDTO();

        dto.setId(privilege.getId());
        dto.setModule(privilege.getModule());
        dto.setPermissionName(privilege.getPermissionName());
        dto.setPermissionCode(privilege.getPermissionCode());
        dto.setPageLink(privilege.getPageLink());
        dto.setDisplayOrder(privilege.getDisplayOrder());
        dto.setActive(privilege.getActive());

        return dto;
    }

    // ==========================================
    // DTO -> ENTITY
    // ==========================================
    private Privilege convertToEntity(PrivilegeDTO dto) {

        Privilege privilege = new Privilege();

        privilege.setModule(dto.getModule());
        privilege.setPermissionName(dto.getPermissionName());
        privilege.setPermissionCode(dto.getPermissionCode());
        privilege.setPageLink(dto.getPageLink());
        privilege.setDisplayOrder(dto.getDisplayOrder());
        privilege.setActive(dto.getActive());

        return privilege;
    }

}