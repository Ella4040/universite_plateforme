package com.example.etudiant.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.example.etudiant.service.EtudiantService;
import com.example.etudiant.dto.EtudiantDTO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("service", "etudiant-service");
        return response;
    }

    @GetMapping
    public ResponseEntity<List<EtudiantDTO>> getAllEtudiants() {
        return ResponseEntity.ok(etudiantService.getAllEtudiants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EtudiantDTO> getEtudiantById(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.getEtudiantById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<EtudiantDTO> getEtudiantByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(etudiantService.getEtudiantByUserId(userId));
    }

    @GetMapping("/ine/{ine}")
    public ResponseEntity<EtudiantDTO> getEtudiantByIne(@PathVariable String ine) {
        return ResponseEntity.ok(etudiantService.getEtudiantByIne(ine));
    }

    @PostMapping
    public ResponseEntity<EtudiantDTO> createEtudiant(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(etudiantService.createEtudiant(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EtudiantDTO> updateEtudiant(@PathVariable Long id, @RequestBody EtudiantDTO etudiantDTO) {
        return ResponseEntity.ok(etudiantService.updateEtudiant(id, etudiantDTO));
    }

    @GetMapping("/{id}/inscriptions")
    public ResponseEntity<?> getInscriptions(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.getInscriptions(id));
    }

    @PostMapping("/{id}/diplomes")
    public ResponseEntity<?> addDiplome(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        etudiantService.addDiplome(id, request);
        return ResponseEntity.ok(Map.of("message", "Diplôme ajouté avec succès"));
    }

    @GetMapping("/cours")
    public ResponseEntity<List<Map<String, Object>>> getCours() {
        // Données temporaires en attendant l'implémentation
        List<Map<String, Object>> cours = List.of();
        return ResponseEntity.ok(cours);
    }

    @GetMapping("/documents")
    public ResponseEntity<List<Map<String, Object>>> getDocuments() {
        List<Map<String, Object>> documents = List.of();
        return ResponseEntity.ok(documents);
    }

    @GetMapping("/stages")
    public ResponseEntity<List<Map<String, Object>>> getStages() {
        List<Map<String, Object>> stages = List.of();
        return ResponseEntity.ok(stages);
    }
}
