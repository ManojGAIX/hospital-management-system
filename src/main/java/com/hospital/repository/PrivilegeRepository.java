package com.hospital.repository;

import com.hospital.model.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {

    List<Privilege> findByActiveTrueOrderByModuleAscDisplayOrderAsc();
    
    boolean existsByPermissionCode(String permissionCode);
    
    boolean existsByPermissionCodeAndIdNot(String permissionCode, Long id);

}