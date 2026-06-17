package com.example.insertion.service;

import com.example.insertion.dto.StageDTO;
import com.example.insertion.dto.PartenaireDTO;
import com.example.insertion.dto.StatistiquesInsertionDTO;
import com.example.insertion.model.Stage;
import com.example.insertion.model.Partenaire;
import com.example.insertion.model.RegistreContact;
import com.example.insertion.repository.StageRepository;
import com.example.insertion.repository.PartenaireRepository;
import com.example.insertion.repository.RegistreContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class InsertionService {
    
    @Autowired
    private StageRepository stageRepository;
    
    @Autowired
    private PartenaireRepository partenaireRepository;
    
    @Autowired
    private RegistreContactRepository registreContactRepository;
    
    // Stages
    public List<StageDTO> getAllStages() {
        return stageRepository.findAll().stream()
            .map(this::convertToStageDTO)
            .collect(Collectors.toList());
    }
    
    public StageDTO getStageById(Long id) {
        Stage stage = stageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Stage non trouvé"));
        return convertToStageDTO(stage);
    }
    
    public List<StageDTO> getStagesByEtudiant(Long etudiantId) {
        return stageRepository.findByEtudiantId(etudiantId).stream()
            .map(this::convertToStageDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public StageDTO createStage(StageDTO stageDTO) {
        Stage stage = new Stage();
        stage.setEtudiantId(stageDTO.getEtudiantId());
        stage.setTitreStage(stageDTO.getTitreStage());
        stage.setDateDebut(stageDTO.getDateDebut());
        stage.setDateFin(stageDTO.getDateFin());
        
        if (stageDTO.getPartenaireId() != null) {
            Partenaire partenaire = partenaireRepository.findById(stageDTO.getPartenaireId())
                .orElseThrow(() -> new RuntimeException("Partenaire non trouvé"));
            stage.setPartenaire(partenaire);
        }
        
        return convertToStageDTO(stageRepository.save(stage));
    }
    
    @Transactional
    public void updateBilan(Long id, String bilan) {
        Stage stage = stageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Stage non trouvé"));
        stage.setBilan(bilan);
        stageRepository.save(stage);
    }
    
    // Partenaires
    public List<PartenaireDTO> getAllPartenaires() {
        return partenaireRepository.findAll().stream()
            .map(this::convertToPartenaireDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public PartenaireDTO createPartenaire(PartenaireDTO partenaireDTO) {
        Partenaire partenaire = new Partenaire();
        partenaire.setNom(partenaireDTO.getNom());
        partenaire.setSecteurActivite(partenaireDTO.getSecteurActivite());
        partenaire.setContactNom(partenaireDTO.getContactNom());
        partenaire.setContactEmail(partenaireDTO.getContactEmail());
        partenaire.setContactTelephone(partenaireDTO.getContactTelephone());
        partenaire.setAdresse(partenaireDTO.getAdresse());
        partenaire.setDateConvention(partenaireDTO.getDateConvention());
        
        return convertToPartenaireDTO(partenaireRepository.save(partenaire));
    }
    
    // Statistiques
    public StatistiquesInsertionDTO getStatistiquesInsertion() {
        StatistiquesInsertionDTO stats = new StatistiquesInsertionDTO();
        
        List<Stage> stages = stageRepository.findAll();
        List<Stage> stagesAvecBilan = stages.stream().filter(s -> s.getBilan() != null).collect(Collectors.toList());
        
        // Statistiques emploi
        long versAutoEmploi = stagesAvecBilan.stream()
            .filter(s -> s.getBilan().toLowerCase().contains("auto-emploi"))
            .count();
        long versEmploiSalarie = stagesAvecBilan.stream()
            .filter(s -> s.getBilan().toLowerCase().contains("salarié") || s.getBilan().toLowerCase().contains("cdi"))
            .count();
        
        stats.setTotalStages((long) stages.size());
        stats.setStagesAvecBilan((long) stagesAvecBilan.size());
        stats.setVersAutoEmploi(versAutoEmploi);
        stats.setVersEmploiSalarie(versEmploiSalarie);
        stats.setTauxInsertion(stagesAvecBilan.size() > 0 ? 
            ((double)(versAutoEmploi + versEmploiSalarie) / stagesAvecBilan.size()) * 100 : 0);
        
        // Statistiques par secteur
        Map<String, Long> stagesParSecteur = stages.stream()
            .filter(s -> s.getPartenaire() != null)
            .collect(Collectors.groupingBy(
                s -> s.getPartenaire().getSecteurActivite(),
                Collectors.counting()
            ));
        stats.setStagesParSecteur(stagesParSecteur);
        
        // Top partenaires
        Map<String, Long> topPartenaires = stages.stream()
            .filter(s -> s.getPartenaire() != null)
            .collect(Collectors.groupingBy(
                s -> s.getPartenaire().getNom(),
                Collectors.counting()
            ));
        stats.setTopPartenaires(topPartenaires);
        
        return stats;
    }
    
    public byte[] exportStatistiquesPDF() throws Exception {
        // Implémentation avec iText
        StatistiquesInsertionDTO stats = getStatistiquesInsertion();
        // Code PDF generation ici
        return new byte[0];
    }
    
    public byte[] exportStatistiquesExcel() throws Exception {
        // Implémentation avec Apache POI
        StatistiquesInsertionDTO stats = getStatistiquesInsertion();
        // Code Excel generation ici
        return new byte[0];
    }
    
    // Registre contacts
    public List<RegistreContact> getRegistreContacts(Long etudiantId) {
        return registreContactRepository.findByEtudiantIdOrderByDateContactDesc(etudiantId);
    }
    
    @Transactional
    public void addContact(Map<String, Object> request) {
        RegistreContact contact = new RegistreContact();
        contact.setEtudiantId(Long.valueOf(request.get("etudiantId").toString()));
        contact.setType((String) request.get("type"));
        contact.setNotes((String) request.get("notes"));
        contact.setProchaineAction((String) request.get("prochaineAction"));
        contact.setDateContact(java.time.LocalDateTime.now());
        
        registreContactRepository.save(contact);
    }
    
    private StageDTO convertToStageDTO(Stage stage) {
        StageDTO dto = new StageDTO();
        dto.setId(stage.getId());
        dto.setEtudiantId(stage.getEtudiantId());
        dto.setTitreStage(stage.getTitreStage());
        dto.setDateDebut(stage.getDateDebut());
        dto.setDateFin(stage.getDateFin());
        dto.setBilan(stage.getBilan());
        dto.setNote(stage.getNote());
        if (stage.getPartenaire() != null) {
            dto.setPartenaireId(stage.getPartenaire().getId());
            dto.setPartenaireNom(stage.getPartenaire().getNom());
        }
        return dto;
    }
    
    private PartenaireDTO convertToPartenaireDTO(Partenaire partenaire) {
        PartenaireDTO dto = new PartenaireDTO();
        dto.setId(partenaire.getId());
        dto.setNom(partenaire.getNom());
        dto.setSecteurActivite(partenaire.getSecteurActivite());
        dto.setContactNom(partenaire.getContactNom());
        dto.setContactEmail(partenaire.getContactEmail());
        dto.setContactTelephone(partenaire.getContactTelephone());
        dto.setAdresse(partenaire.getAdresse());
        dto.setDateConvention(partenaire.getDateConvention());
        return dto;
    }
}
