package com.example.admin.service;

import com.example.admin.dto.DocumentDTO;
import com.example.admin.dto.BudgetDTO;
import com.example.admin.model.Document;
import com.example.admin.model.BudgetPrevisionnel;
import com.example.admin.model.BudgetRealise;
import com.example.admin.model.Personnel;
import com.example.admin.repository.DocumentRepository;
import com.example.admin.repository.BudgetPrevisionnelRepository;
import com.example.admin.repository.BudgetRealiseRepository;
import com.example.admin.repository.PersonnelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {
    
    @Autowired
    private DocumentRepository documentRepository;
    
    @Autowired
    private BudgetPrevisionnelRepository budgetPrevisionnelRepository;
    
    @Autowired
    private BudgetRealiseRepository budgetRealiseRepository;
    
    @Autowired
    private PersonnelRepository personnelRepository;
    
    // Documents
    public List<DocumentDTO> getAllDocuments() {
        return documentRepository.findAll().stream()
            .map(this::convertToDocumentDTO)
            .collect(Collectors.toList());
    }
    
    public DocumentDTO getDocumentById(Long id) {
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Document non trouvé"));
        return convertToDocumentDTO(document);
    }
    
    public List<DocumentDTO> getDocumentsByType(String type) {
        return documentRepository.findByTypeDoc(type).stream()
            .map(this::convertToDocumentDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public DocumentDTO createDocument(DocumentDTO documentDTO) {
        Document document = new Document();
        document.setTitre(documentDTO.getTitre());
        document.setTypeDoc(documentDTO.getTypeDoc());
        document.setContenu(documentDTO.getContenu());
        document.setFichierUrl(documentDTO.getFichierUrl());
        document.setUserIdCreateur(documentDTO.getUserIdCreateur());
        document.setEstPublic(documentDTO.getEstPublic());
        
        return convertToDocumentDTO(documentRepository.save(document));
    }
    
    @Transactional
    public DocumentDTO updateDocument(Long id, DocumentDTO documentDTO) {
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Document non trouvé"));
        
        document.setTitre(documentDTO.getTitre());
        document.setContenu(documentDTO.getContenu());
        document.setEstPublic(documentDTO.getEstPublic());
        
        return convertToDocumentDTO(documentRepository.save(document));
    }
    
    @Transactional
    public void deleteDocument(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new RuntimeException("Document non trouvé");
        }
        documentRepository.deleteById(id);
    }
    
    // Budget
    public List<BudgetDTO> getAllBudgetPrevisionnel() {
        return budgetPrevisionnelRepository.findAll().stream()
            .map(this::convertToBudgetDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public BudgetDTO addBudgetPrevisionnel(BudgetDTO budgetDTO) {
        BudgetPrevisionnel budget = new BudgetPrevisionnel();
        budget.setAnnee(budgetDTO.getAnnee());
        budget.setMontantTotal(budgetDTO.getMontant());
        budget.setNoteOrientation(budgetDTO.getDescription());
        
        return convertToBudgetDTO(budgetPrevisionnelRepository.save(budget));
    }
    
    public List<BudgetDTO> getAllBudgetRealise() {
        return budgetRealiseRepository.findAll().stream()
            .map(this::convertToBudgetRealiseDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public BudgetDTO addBudgetRealise(BudgetDTO budgetDTO) {
        BudgetRealise budget = new BudgetRealise();
        budget.setAnnee(budgetDTO.getAnnee());
        budget.setMontant(budgetDTO.getMontant());
        budget.setDescriptionDepense(budgetDTO.getDescription());
        budget.setDateDepense(budgetDTO.getDateDepense());
        
        return convertToBudgetRealiseDTO(budgetRealiseRepository.save(budget));
    }
    
    public Map<String, Object> getBudgetRapport(Integer annee) {
        Map<String, Object> rapport = new HashMap<>();
        
        List<BudgetPrevisionnel> previsionnels = budgetPrevisionnelRepository.findByAnnee(annee);
        List<BudgetRealise> realises = budgetRealiseRepository.findByAnnee(annee);
        
        double totalPrevisionnel = previsionnels.stream().mapToDouble(BudgetPrevisionnel::getMontantTotal).sum();
        double totalRealise = realises.stream().mapToDouble(BudgetRealise::getMontant).sum();
        
        rapport.put("annee", annee);
        rapport.put("totalPrevisionnel", totalPrevisionnel);
        rapport.put("totalRealise", totalRealise);
        rapport.put("ecart", totalPrevisionnel - totalRealise);
        rapport.put("tauxExecution", totalPrevisionnel > 0 ? (totalRealise / totalPrevisionnel) * 100 : 0);
        
        return rapport;
    }
    
    // Personnel
    public List<Personnel> getAllPersonnel() {
        return personnelRepository.findAll();
    }
    
    public Personnel getPersonnelById(Long id) {
        return personnelRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Personnel non trouvé"));
    }
    
    @Transactional
    public Personnel createPersonnel(Map<String, Object> request) {
        Personnel personnel = new Personnel();
        personnel.setUserId(Long.valueOf(request.get("userId").toString()));
        personnel.setMatricule((String) request.get("matricule"));
        personnel.setFonction((String) request.get("fonction"));
        personnel.setDepartement((String) request.get("departement"));
        personnel.setDateEmbauche(java.time.LocalDate.parse((String) request.get("dateEmbauche")));
        personnel.setSalaire(Double.valueOf(request.get("salaire").toString()));
        personnel.setStatut((String) request.get("statut"));
        
        return personnelRepository.save(personnel);
    }
    
    // Statistiques
    public Map<String, Object> getGlobalStatistiques() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalDocuments", documentRepository.count());
        stats.put("totalPersonnel", personnelRepository.count());
        
        return stats;
    }
    
    private DocumentDTO convertToDocumentDTO(Document document) {
        DocumentDTO dto = new DocumentDTO();
        dto.setId(document.getId());
        dto.setTitre(document.getTitre());
        dto.setTypeDoc(document.getTypeDoc());
        dto.setContenu(document.getContenu());
        dto.setFichierUrl(document.getFichierUrl());
        dto.setDateCreation(document.getDateCreation());
        dto.setUserIdCreateur(document.getUserIdCreateur());
        dto.setEstPublic(document.getEstPublic());
        return dto;
    }
    
    private BudgetDTO convertToBudgetDTO(BudgetPrevisionnel budget) {
        BudgetDTO dto = new BudgetDTO();
        dto.setId(budget.getId());
        dto.setAnnee(budget.getAnnee());
        dto.setMontant(budget.getMontantTotal());
        dto.setDescription(budget.getNoteOrientation());
        dto.setType("previsionnel");
        return dto;
    }
    
    private BudgetDTO convertToBudgetRealiseDTO(BudgetRealise budget) {
        BudgetDTO dto = new BudgetDTO();
        dto.setId(budget.getId());
        dto.setAnnee(budget.getAnnee());
        dto.setMontant(budget.getMontant());
        dto.setDescription(budget.getDescriptionDepense());
        dto.setDateDepense(budget.getDateDepense());
        dto.setType("realise");
        return dto;
    }
}
