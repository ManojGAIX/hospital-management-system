package com.hospital.controller;

import com.hospital.dto.PrivilegeDTO;
import com.hospital.service.PrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/privileges")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PrivilegeController {

    private final PrivilegeService privilegeService;

    // ==========================================
    // GET ALL
    // ==========================================
    @GetMapping
    public ResponseEntity<List<PrivilegeDTO>> getAllPrivileges() {

        return ResponseEntity.ok(
                privilegeService.getAllPrivileges()
        );
    }

    // ==========================================
    // GET BY ID
    // ==========================================
    @GetMapping("/{id}")
    public ResponseEntity<PrivilegeDTO> getPrivilege(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                privilegeService.getPrivilege(id)
        );
    }

    // ==========================================
    // CREATE
    // ==========================================
    @PostMapping
    public ResponseEntity<PrivilegeDTO> createPrivilege(
            @RequestBody PrivilegeDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(privilegeService.savePrivilege(dto));
    }

    // ==========================================
    // UPDATE
    // ==========================================
    @PutMapping("/{id}")
    public ResponseEntity<PrivilegeDTO> updatePrivilege(
            @PathVariable Long id,
            @RequestBody PrivilegeDTO dto) {

        return ResponseEntity.ok(
                privilegeService.updatePrivilege(id, dto)
        );
    }

    // ==========================================
    // DELETE
    // ==========================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrivilege(
            @PathVariable Long id) {

        privilegeService.deletePrivilege(id);

        return ResponseEntity.noContent().build();
    }

}