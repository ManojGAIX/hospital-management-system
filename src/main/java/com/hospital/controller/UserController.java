package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.model.Privilege;
import com.hospital.repository.UserRepository;
import com.hospital.repository.PrivilegeRepository; // Create if missing
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PrivilegeRepository privilegeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/privileges")
    public List<Privilege> getAllPrivileges() {
        return privilegeRepository.findAll();
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        // Hash the raw password coming from the React form
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreatedDate(LocalDateTime.now());

        user.setStatus("ACTIVE");

        user.setCreatedBy("ADMIN");
        return userRepository.save(user);
    }
    
    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }
    
    @PutMapping("/users/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User updatedUser) {

        User user = userRepository.findById(id)
                .orElseThrow();

        user.setUsername(updatedUser.getUsername());

        if(updatedUser.getPassword()!=null &&
           !updatedUser.getPassword().isEmpty()) {

            user.setPassword(
                passwordEncoder.encode(
                    updatedUser.getPassword()
                )
            );
        }

        user.setRole(updatedUser.getRole());

        user.setPrivileges(
            updatedUser.getPrivileges()
        );

        return userRepository.save(user);
    }
}
