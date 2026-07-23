package com.hospital.config;

import com.hospital.model.Privilege;
import com.hospital.repository.PrivilegeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrivilegeDataLoader implements CommandLineRunner {

    private final PrivilegeRepository privilegeRepository;

    @Override
    public void run(String... args) {

        for (DefaultPrivilege p : DefaultPrivileges.PRIVILEGES) {

            if (!privilegeRepository.existsByPermissionCode(p.getPermissionCode())) {

                Privilege privilege = new Privilege();

                privilege.setModule(p.getModule());
                privilege.setPermissionName(p.getPermissionName());
                privilege.setPermissionCode(p.getPermissionCode());
                privilege.setPageLink(p.getPageLink());
                privilege.setDisplayOrder(p.getDisplayOrder());
                privilege.setActive(true);

                privilegeRepository.save(privilege);
            }
        }
    }
}