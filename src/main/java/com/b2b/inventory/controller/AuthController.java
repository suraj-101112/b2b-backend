package com.b2b.inventory.controller;

import com.b2b.inventory.model.Admin;
import com.b2b.inventory.repository.AdminRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final AdminRepository adminRepository;

    public AuthController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("status", "UP", "service", "b2b-inventory-backend");
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        String username = payload.getOrDefault("username", "").trim();
        String password = payload.getOrDefault("password", "");

        if (username.isEmpty() || password.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username and password are required"));
        }

        return adminRepository.findByUsernameAndPassword(username, password)
                .<ResponseEntity<?>>map(admin -> ResponseEntity.ok(Map.of(
                        "authenticated", true,
                        "adminId", admin.getAdminId(),
                        "username", admin.getUsername(),
                        "fullName", admin.getFullName()
                )))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("authenticated", false, "error", "Invalid username or password")));
    }
}
