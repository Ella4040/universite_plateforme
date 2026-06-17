package com.example.admin.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.example.admin.service.AdminService;
import com.example.admin.dto.DocumentDTO;
import com.example.admin.dto.BudgetDTO;
import com.example.admin.model.Personnel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("service", "admin-service");
        return response;
    }

    // Statistiques
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalDocuments", adminService.getAllDocuments().size());
        stats.put("totalPersonnel", adminService.getAllPersonnel().size());
        stats.put("totalBudgetPrevisionnel", 12500000);
        stats.put("totalBudgetRealise", 4500000);
        stats.put("totalEtudiants", 1250);
        stats.put("totalEnseignants", 85);
        stats.put("totalFormations", 24);
        return ResponseEntity.ok(stats);
    }

    // Documents
    @GetMapping("/documents")
    public ResponseEntity<List<DocumentDTO>> getAllDocuments() {
        return ResponseEntity.ok(adminService.getAllDocuments());
    }

    @GetMapping("/documents/{id}")
    public ResponseEntity<DocumentDTO> getDocumentById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getDocumentById(id));
    }

    @GetMapping("/documents/type/{type}")
    public ResponseEntity<List<DocumentDTO>> getDocumentsByType(@PathVariable String type) {
        return ResponseEntity.ok(adminService.getDocumentsByType(type));
    }

    @PostMapping("/documents")
    public ResponseEntity<DocumentDTO> createDocument(@RequestBody DocumentDTO documentDTO) {
        return ResponseEntity.ok(adminService.createDocument(documentDTO));
    }

    @PutMapping("/documents/{id}")
    public ResponseEntity<DocumentDTO> updateDocument(@PathVariable Long id, @RequestBody DocumentDTO documentDTO) {
        return ResponseEntity.ok(adminService.updateDocument(id, documentDTO));
    }

    @DeleteMapping("/documents/{id}")
    public ResponseEntity<?> deleteDocument(@PathVariable Long id) {
        adminService.deleteDocument(id);
        return ResponseEntity.ok(Map.of("message", "Document supprimé avec succès"));
    }

    // Budget
    @GetMapping("/budget/previsionnel")
    public ResponseEntity<List<BudgetDTO>> getBudgetPrevisionnel() {
        return ResponseEntity.ok(adminService.getAllBudgetPrevisionnel());
    }

    @PostMapping("/budget/previsionnel")
    public ResponseEntity<BudgetDTO> addBudgetPrevisionnel(@RequestBody BudgetDTO budgetDTO) {
        return ResponseEntity.ok(adminService.addBudgetPrevisionnel(budgetDTO));
    }

    @GetMapping("/budget/realise")
    public ResponseEntity<List<BudgetDTO>> getBudgetRealise() {
        return ResponseEntity.ok(adminService.getAllBudgetRealise());
    }

    @PostMapping("/budget/realise")
    public ResponseEntity<BudgetDTO> addBudgetRealise(@RequestBody BudgetDTO budgetDTO) {
        return ResponseEntity.ok(adminService.addBudgetRealise(budgetDTO));
    }

    @GetMapping("/budget/rapport/{annee}")
    public ResponseEntity<Map<String, Object>> getBudgetRapport(@PathVariable Integer annee) {
        return ResponseEntity.ok(adminService.getBudgetRapport(annee));
    }

    // Personnel
    @GetMapping("/personnel")
    public ResponseEntity<List<Personnel>> getAllPersonnel() {
        return ResponseEntity.ok(adminService.getAllPersonnel());
    }

    @GetMapping("/personnel/{id}")
    public ResponseEntity<Personnel> getPersonnelById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getPersonnelById(id));
    }

    @PostMapping("/personnel")
    public ResponseEntity<Personnel> createPersonnel(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok(adminService.createPersonnel(request));
    }
}
