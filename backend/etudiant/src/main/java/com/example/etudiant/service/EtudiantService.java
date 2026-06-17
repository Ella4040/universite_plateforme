package com.example.etudiant.service;

import com.example.etudiant.dto.EtudiantDTO;
import com.example.etudiant.dto.DiplomeDTO;
import com.example.etudiant.dto.InscriptionDTO;
import com.example.etudiant.model.Etudiant;
import com.example.etudiant.model.Diplome;
import com.example.etudiant.model.Inscription;
import com.example.etudiant.repository.EtudiantRepository;
import com.example.etudiant.repository.DiplomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EtudiantService {
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private DiplomeRepository diplomeRepository;
    
    public EtudiantDTO getEtudiantById(Long id) {
        Etudiant etudiant = etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        return convertToDTO(etudiant);
    }
    
    public EtudiantDTO getEtudiantByUserId(Long userId) {
        Etudiant etudiant = etudiantRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé pour cet utilisateur"));
        return convertToDTO(etudiant);
    }
    
    public EtudiantDTO getEtudiantByIne(String ine) {
        Etudiant etudiant = etudiantRepository.findByIne(ine)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec cet INE"));
        return convertToDTO(etudiant);
    }
    
    public List<EtudiantDTO> getAllEtudiants() {
        return etudiantRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public EtudiantDTO createEtudiant(Map<String, Object> request) {
        String ine = (String) request.get("ine");
        if (etudiantRepository.existsByIne(ine)) {
            throw new RuntimeException("INE déjà existant");
        }
        
        Etudiant etudiant = new Etudiant();
        etudiant.setUserId(Long.valueOf(request.get("userId").toString()));
        etudiant.setIne(ine);
        etudiant.setDateNaissance(java.time.LocalDate.parse((String) request.get("dateNaissance")));
        etudiant.setPromo((String) request.get("promo"));
        etudiant.setAnneeDebut((Integer) request.get("anneeDebut"));
        etudiant.setAnneeSortie((Integer) request.get("anneeSortie"));
        etudiant.setTelephone((String) request.get("telephone"));
        etudiant.setAdresse((String) request.get("adresse"));
        
        return convertToDTO(etudiantRepository.save(etudiant));
    }
    
    @Transactional
    public EtudiantDTO updateEtudiant(Long id, EtudiantDTO etudiantDTO) {
        Etudiant etudiant = etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        
        etudiant.setPromo(etudiantDTO.getPromo());
        etudiant.setAnneeSortie(etudiantDTO.getAnneeSortie());
        etudiant.setTelephone(etudiantDTO.getTelephone());
        etudiant.setAdresse(etudiantDTO.getAdresse());
        
        return convertToDTO(etudiantRepository.save(etudiant));
    }
    
    @Transactional
    public void addDiplome(Long etudiantId, Map<String, Object> request) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        
        Diplome diplome = new Diplome();
        diplome.setEtudiant(etudiant);
        diplome.setNomDiplome((String) request.get("nomDiplome"));
        diplome.setAnneeObtention((Integer) request.get("anneeObtention"));
        diplome.setEtablissement((String) request.get("etablissement"));
        
        diplomeRepository.save(diplome);
    }
    
    public List<InscriptionDTO> getInscriptions(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        
        return etudiant.getInscriptions().stream()
            .map(this::convertToInscriptionDTO)
            .collect(Collectors.toList());
    }
    
    private EtudiantDTO convertToDTO(Etudiant etudiant) {
        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(etudiant.getId());
        dto.setUserId(etudiant.getUserId());
        dto.setIne(etudiant.getIne());
        dto.setDateNaissance(etudiant.getDateNaissance());
        dto.setPromo(etudiant.getPromo());
        dto.setAnneeDebut(etudiant.getAnneeDebut());
        dto.setAnneeSortie(etudiant.getAnneeSortie());
        dto.setTelephone(etudiant.getTelephone());
        dto.setAdresse(etudiant.getAdresse());
        
        if (etudiant.getDiplomes() != null) {
            dto.setDiplomes(etudiant.getDiplomes().stream()
                .map(this::convertToDiplomeDTO)
                .collect(Collectors.toList()));
        }
        
        if (etudiant.getInscriptions() != null) {
            dto.setInscriptions(etudiant.getInscriptions().stream()
                .map(this::convertToInscriptionDTO)
                .collect(Collectors.toList()));
        }
        
        return dto;
    }
    
    private DiplomeDTO convertToDiplomeDTO(Diplome diplome) {
        DiplomeDTO dto = new DiplomeDTO();
        dto.setId(diplome.getId());
        dto.setNomDiplome(diplome.getNomDiplome());
        dto.setAnneeObtention(diplome.getAnneeObtention());
        dto.setEtablissement(diplome.getEtablissement());
        return dto;
    }
    
    private InscriptionDTO convertToInscriptionDTO(Inscription inscription) {
        InscriptionDTO dto = new InscriptionDTO();
        dto.setId(inscription.getId());
        dto.setFormationId(inscription.getFormationId());
        dto.setAnneeAcademique(inscription.getAnneeAcademique());
        dto.setDateInscription(inscription.getDateInscription());
        dto.setStatut(inscription.getStatut());
        return dto;
    }
}
