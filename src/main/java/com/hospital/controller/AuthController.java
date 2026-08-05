package com.hospital.controller;

import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.LoginRequest;
import com.hospital.dto.LoginResponse;
import com.hospital.exceptionHandler.ResourceNotFoundException;
import com.hospital.model.Privilege;
import com.hospital.model.User;
import com.hospital.repository.UserRepository;
import com.hospital.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid credentials");
        }

        String token = jwtUtil.generateToken(user);

        LoginResponse response = new LoginResponse();

        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());

        response.setPermissions(
        	    user.getPrivileges()
        	        .stream()
        	        .map(Privilege::getPermissionCode)
        	        .filter(Objects::nonNull)
        	        .collect(Collectors.toList())
        	);

        	response.setPageLinks(
        	    user.getPrivileges()
        	        .stream()
        	        .map(Privilege::getPageLink)
        	        .filter(Objects::nonNull)
        	        .collect(Collectors.toList())
        	);

        return response;
    }
}