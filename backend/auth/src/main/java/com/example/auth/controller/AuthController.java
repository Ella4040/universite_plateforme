package com.example.auth.controller;

import com.example.auth.model.User;
import com.example.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "OK", "service", "auth-service");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        
        System.out.println("=== LOGIN SIMPLE ===");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isEmpty()) {
            System.out.println("User not found");
            return ResponseEntity.status(401).body(Map.of("error", "Email ou mot de passe incorrect"));
        }
        
        User user = userOpt.get();
        System.out.println("User found: " + user.getEmail());
        
        // Vérification simple sans BCrypt (pour test)
        if (!"admin123".equals(password)) {
            System.out.println("Password incorrect (admin123 expected)");
            return ResponseEntity.status(401).body(Map.of("error", "Email ou mot de passe incorrect"));
        }
        
        String token = "test-token-" + System.currentTimeMillis();
        
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("email", user.getEmail());
        userMap.put("nom", user.getNom());
        userMap.put("prenom", user.getPrenom());
        userMap.put("role", user.getRole().getNom());
        response.put("user", userMap);
        
        return ResponseEntity.ok(response);
    }
}
