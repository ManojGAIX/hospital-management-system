package com.hospital.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.dto.UserDTO;
import com.hospital.model.Privilege;
import com.hospital.model.User;
import com.hospital.repository.PrivilegeRepository;
import com.hospital.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PrivilegeRepository privilegeRepo;

    // =====================================
    // GET ALL USERS
    // =====================================

    public List<UserDTO> getAllUsers() {

        return userRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // =====================================
    // SAVE USER
    // =====================================

    public UserDTO save(UserDTO dto) {

        if (userRepo.existsByUsername(dto.getUsername())) {

            throw new RuntimeException(
                    "Username already exists");
        }

        User user = new User();

        user.setUsername(dto.getUsername());

        user.setPassword(dto.getPassword());

        user.setRole(dto.getRole());

        user.setStatus(dto.getStatus());

        user.setCreatedBy("ADMIN");

        List<Privilege> privileges =
                privilegeRepo.findAllById(
                        dto.getPrivilegeIds());

        user.setPrivileges(privileges);

        user = userRepo.save(user);

        return convertToDTO(user);
    }

    // =====================================
    // UPDATE USER
    // =====================================

    public UserDTO update(
            Long id,
            UserDTO dto) {

        User user =
                userRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        user.setRole(dto.getRole());

        user.setStatus(dto.getStatus());

        List<Privilege> privileges =
                privilegeRepo.findAllById(
                        dto.getPrivilegeIds());

        user.setPrivileges(privileges);

        user = userRepo.save(user);

        return convertToDTO(user);
    }

    // =====================================
    // TOGGLE STATUS
    // =====================================

    public void toggleStatus(Long id) {

        User user =
                userRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        if ("ACTIVE".equals(user.getStatus())) {

            user.setStatus("INACTIVE");

        } else {

            user.setStatus("ACTIVE");
        }

        userRepo.save(user);
    }

    // =====================================
    // RESET PASSWORD
    // =====================================

    public void resetPassword(
            Long id,
            String newPassword) {

        User user =
                userRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        user.setPassword(newPassword);

        userRepo.save(user);
    }

    // =====================================
    // UPDATE LAST LOGIN
    // =====================================

    public void updateLastLogin(
            String username) {

        userRepo.findByUsername(username)
                .ifPresent(user -> {

                    user.setLastLogin(
                            LocalDateTime.now());

                    userRepo.save(user);
                });
    }

    // =====================================
    // DTO CONVERSION
    // =====================================

    private UserDTO convertToDTO(User user) {

        UserDTO dto = new UserDTO();

        dto.setId(user.getId());

        dto.setUsername(user.getUsername());

        dto.setRole(user.getRole());

        dto.setStatus(user.getStatus());

        dto.setCreatedBy(user.getCreatedBy());

        dto.setCreatedDate(user.getCreatedDate());

        dto.setUpdatedDate(user.getUpdatedDate());

        dto.setLastLogin(user.getLastLogin());

        dto.setPrivilegeIds(
                user.getPrivileges()
                        .stream()
                        .map(Privilege::getId)
                        .collect(Collectors.toList()));

        return dto;
    }
}