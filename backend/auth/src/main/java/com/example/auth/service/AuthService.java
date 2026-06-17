package com.example.auth.service;

import com.example.auth.dto.LoginRequest;
import com.example.auth.dto.LoginResponse;
import com.example.auth.model.User;
import com.example.auth.model.Role;
import com.example.auth.repository.UserRepository;
import com.example.auth.repository.RoleRepository;
import com.example.auth.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    // PasswordEncoder local (ne dépend pas de Spring Security)
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public LoginResponse authenticate(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().getNom());
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("nom", user.getNom());
        userMap.put("prenom", user.getPrenom());
        userMap.put("email", user.getEmail());
        userMap.put("role", user.getRole().getNom());
        response.setUser(userMap);
        
        return response;
    }
    
    public User register(Map<String, Object> request) {
        String email = (String) request.get("email");
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email déjà utilisé");
        }
        
        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode((String) request.get("password")));
        user.setNom((String) request.get("nom"));
        user.setPrenom((String) request.get("prenom"));
        
        String roleName = (String) request.getOrDefault("role", "etudiant");
        Role role = roleRepository.findByNom(roleName)
            .orElseThrow(() -> new RuntimeException("Rôle non trouvé"));
        user.setRole(role);
        
        return userRepository.save(user);
    }
    
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }
}
