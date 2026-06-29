package com.hospital.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================================
    // LOGIN DETAILS
    // =========================================

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String role;

    // ACTIVE / INACTIVE
    private String status = "ACTIVE";

    // =========================================
    // AUDIT FIELDS
    // =========================================

    private String createdBy;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    private LocalDateTime lastLogin;

    // =========================================
    // PRIVILEGES
    // =========================================

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_privileges",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "privilege_id")
    )
    private List<Privilege> privileges = new ArrayList<>();

    // =========================================
    // AUTO AUDIT
    // =========================================

    @PrePersist
    public void prePersist() {

        createdDate = LocalDateTime.now();

        updatedDate = LocalDateTime.now();

        if (status == null) {
            status = "ACTIVE";
        }
    }

    @PreUpdate
    public void preUpdate() {

        updatedDate = LocalDateTime.now();
    }
}