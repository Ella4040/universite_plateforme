package com.example.formation.service;

import com.example.formation.dto.FormationDTO;
import com.example.formation.dto.EmploiTempsDTO;
import com.example.formation.model.Formation;
import com.example.formation.model.EmploiTemps;
import com.example.formation.model.FormateurFormation;
import com.example.formation.repository.FormationRepository;
import com.example.formation.repository.EmploiTempsRepository;
import com.example.formation.repository.FormateurFormationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FormationService {
    
    @Autowired
    private FormationRepository formationRepository;
    
    @Autowired
    private EmploiTempsRepository emploiTempsRepository;
    
    @Autowired
    private FormateurFormationRepository formateurFormationRepository;
    
    public List<FormationDTO> getAllFormations() {
        return formationRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public FormationDTO getFormationById(Long id) {
        Formation formation = formationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée"));
        return convertToDTO(formation);
    }
    
    public FormationDTO getFormationByCode(String code) {
        Formation formation = formationRepository.findByCode(code)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée avec ce code"));
        return convertToDTO(formation);
    }
    
    public List<FormationDTO> getFormationsByNiveau(String niveau) {
        return formationRepository.findByNiveau(niveau).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public FormationDTO createFormation(FormationDTO formationDTO) {
        if (formationRepository.findByCode(formationDTO.getCode()).isPresent()) {
            throw new RuntimeException("Une formation avec ce code existe déjà");
        }
        
        Formation formation = new Formation();
        formation.setCode(formationDTO.getCode());
        formation.setTitre(formationDTO.getTitre());
        formation.setDescription(formationDTO.getDescription());
        formation.setDateDebut(formationDTO.getDateDebut());
        formation.setDateFin(formationDTO.getDateFin());
        formation.setNiveau(formationDTO.getNiveau());
        formation.setMontant(formationDTO.getMontant());
        formation.setTypeFinancement(formationDTO.getTypeFinancement());
        formation.setNbFormesH(formationDTO.getNbFormesH());
        formation.setNbFormesF(formationDTO.getNbFormesF());
        formation.setDureeMois(formationDTO.getDureeMois());
        
        return convertToDTO(formationRepository.save(formation));
    }
    
    @Transactional
    public FormationDTO updateFormation(Long id, FormationDTO formationDTO) {
        Formation formation = formationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée"));
        
        formation.setTitre(formationDTO.getTitre());
        formation.setDescription(formationDTO.getDescription());
        formation.setDateDebut(formationDTO.getDateDebut());
        formation.setDateFin(formationDTO.getDateFin());
        formation.setNiveau(formationDTO.getNiveau());
        formation.setMontant(formationDTO.getMontant());
        formation.setTypeFinancement(formationDTO.getTypeFinancement());
        formation.setNbFormesH(formationDTO.getNbFormesH());
        formation.setNbFormesF(formationDTO.getNbFormesF());
        formation.setDureeMois(formationDTO.getDureeMois());
        
        return convertToDTO(formationRepository.save(formation));
    }
    
    @Transactional
    public void deleteFormation(Long id) {
        if (!formationRepository.existsById(id)) {
            throw new RuntimeException("Formation non trouvée");
        }
        formationRepository.deleteById(id);
    }
    
    public List<EmploiTempsDTO> getEmploisTemps(Long formationId) {
        return emploiTempsRepository.findByFormationId(formationId).stream()
            .map(this::convertToEmploiTempsDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public void addEmploiTemps(Long formationId, EmploiTempsDTO emploiTempsDTO) {
        Formation formation = formationRepository.findById(formationId)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée"));
        
        EmploiTemps emploiTemps = new EmploiTemps();
        emploiTemps.setFormation(formation);
        emploiTemps.setFormateurId(emploiTempsDTO.getFormateurId());
        emploiTemps.setIntituleCours(emploiTempsDTO.getIntituleCours());
        emploiTemps.setSalle(emploiTempsDTO.getSalle());
        emploiTemps.setDateHeureDebut(emploiTempsDTO.getDateHeureDebut());
        emploiTemps.setDureeHeures(emploiTempsDTO.getDureeHeures());
        emploiTemps.setTypeCours(emploiTempsDTO.getTypeCours());
        
        emploiTempsRepository.save(emploiTemps);
    }
    
    @Transactional
    public void assignFormateur(Long formationId, Map<String, Object> request) {
        Formation formation = formationRepository.findById(formationId)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée"));
        
        FormateurFormation ff = new FormateurFormation();
        ff.setFormation(formation);
        ff.setFormateurId(Long.valueOf(request.get("formateurId").toString()));
        ff.setRole((String) request.get("role"));
        
        formateurFormationRepository.save(ff);
    }
    
    public Map<String, Object> getStatistiques() {
        Map<String, Object> stats = new HashMap<>();
        List<Formation> formations = formationRepository.findAll();
        
        long totalFormations = formations.size();
        long totalEtudiantsH = formations.stream().mapToInt(Formation::getNbFormesH).sum();
        long totalEtudiantsF = formations.stream().mapToInt(Formation::getNbFormesF).sum();
        double totalMontant = formations.stream().mapToDouble(Formation::getMontant).sum();
        
        stats.put("totalFormations", totalFormations);
        stats.put("totalEtudiantsH", totalEtudiantsH);
        stats.put("totalEtudiantsF", totalEtudiantsF);
        stats.put("totalEtudiants", totalEtudiantsH + totalEtudiantsF);
        stats.put("totalMontant", totalMontant);
        
        return stats;
    }
    
    private FormationDTO convertToDTO(Formation formation) {
        FormationDTO dto = new FormationDTO();
        dto.setId(formation.getId());
        dto.setCode(formation.getCode());
        dto.setTitre(formation.getTitre());
        dto.setDescription(formation.getDescription());
        dto.setDateDebut(formation.getDateDebut());
        dto.setDateFin(formation.getDateFin());
        dto.setNiveau(formation.getNiveau());
        dto.setMontant(formation.getMontant());
        dto.setTypeFinancement(formation.getTypeFinancement());
        dto.setNbFormesH(formation.getNbFormesH());
        dto.setNbFormesF(formation.getNbFormesF());
        dto.setDureeMois(formation.getDureeMois());
        return dto;
    }
    
    private EmploiTempsDTO convertToEmploiTempsDTO(EmploiTemps emploiTemps) {
        EmploiTempsDTO dto = new EmploiTempsDTO();
        dto.setId(emploiTemps.getId());
        dto.setFormationId(emploiTemps.getFormation().getId());
        dto.setFormateurId(emploiTemps.getFormateurId());
        dto.setIntituleCours(emploiTemps.getIntituleCours());
        dto.setSalle(emploiTemps.getSalle());
        dto.setDateHeureDebut(emploiTemps.getDateHeureDebut());
        dto.setDureeHeures(emploiTemps.getDureeHeures());
        dto.setTypeCours(emploiTemps.getTypeCours());
        return dto;
    }
}
