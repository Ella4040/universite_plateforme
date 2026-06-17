package com.example.communication.service;

import com.example.communication.dto.CompteRenduDTO;
import com.example.communication.dto.NotificationDTO;
import com.example.communication.model.CompteRendu;
import com.example.communication.model.Notification;
import com.example.communication.repository.CompteRenduRepository;
import com.example.communication.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CommunicationService {
    
    @Autowired
    private CompteRenduRepository compteRenduRepository;
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    // Comptes rendus
    public List<CompteRenduDTO> getAllComptesRendus() {
        return compteRenduRepository.findAllByOrderByDateEvenementDesc().stream()
            .map(this::convertToCompteRenduDTO)
            .collect(Collectors.toList());
    }
    
    public CompteRenduDTO getCompteRenduById(Long id) {
        CompteRendu cr = compteRenduRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Compte rendu non trouvé"));
        return convertToCompteRenduDTO(cr);
    }
    
    public List<CompteRenduDTO> getComptesRendusByType(String type) {
        return compteRenduRepository.findByTypeOrderByDateEvenementDesc(type).stream()
            .map(this::convertToCompteRenduDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public CompteRenduDTO createCompteRendu(CompteRenduDTO compteRenduDTO) {
        CompteRendu cr = new CompteRendu();
        cr.setTitre(compteRenduDTO.getTitre());
        cr.setType(compteRenduDTO.getType());
        cr.setContenu(compteRenduDTO.getContenu());
        cr.setDateEvenement(compteRenduDTO.getDateEvenement());
        cr.setCreateurId(compteRenduDTO.getCreateurId());
        cr.setFichierUrl(compteRenduDTO.getFichierUrl());
        
        return convertToCompteRenduDTO(compteRenduRepository.save(cr));
    }
    
    @Transactional
    public CompteRenduDTO updateCompteRendu(Long id, CompteRenduDTO compteRenduDTO) {
        CompteRendu cr = compteRenduRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Compte rendu non trouvé"));
        
        cr.setTitre(compteRenduDTO.getTitre());
        cr.setContenu(compteRenduDTO.getContenu());
        cr.setFichierUrl(compteRenduDTO.getFichierUrl());
        
        return convertToCompteRenduDTO(compteRenduRepository.save(cr));
    }
    
    @Transactional
    public void deleteCompteRendu(Long id) {
        if (!compteRenduRepository.existsById(id)) {
            throw new RuntimeException("Compte rendu non trouvé");
        }
        compteRenduRepository.deleteById(id);
    }
    
    // Notifications
    public List<NotificationDTO> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserIdOrderByDateCreationDesc(userId).stream()
            .map(this::convertToNotificationDTO)
            .collect(Collectors.toList());
    }
    
    public List<NotificationDTO> getNotificationsNonLues(Long userId) {
        return notificationRepository.findByUserIdAndEstLuFalseOrderByDateCreationDesc(userId).stream()
            .map(this::convertToNotificationDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public void createNotification(NotificationDTO notificationDTO) {
        Notification notification = new Notification();
        notification.setTitre(notificationDTO.getTitre());
        notification.setMessage(notificationDTO.getMessage());
        notification.setUserId(notificationDTO.getUserId());
        notification.setEstLu(false);
        
        notificationRepository.save(notification);
    }
    
    @Transactional
    public void notifierNouveauCompteRendu(Long compteRenduId) {
        CompteRendu cr = compteRenduRepository.findById(compteRenduId)
            .orElseThrow(() -> new RuntimeException("Compte rendu non trouvé"));
        
        // Récupérer tous les utilisateurs (simulation - à implémenter avec user-service)
        List<Long> allUserIds = List.of(1L, 2L, 3L); // À remplacer par appel réel
        
        for (Long userId : allUserIds) {
            Notification notification = new Notification();
            notification.setTitre("Nouveau compte rendu");
            notification.setMessage("Un nouveau compte rendu '" + cr.getTitre() + "' a été publié");
            notification.setUserId(userId);
            notification.setEstLu(false);
            notificationRepository.save(notification);
        }
    }
    
    @Transactional
    public void marquerCommeLu(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        notification.setEstLu(true);
        notificationRepository.save(notification);
    }
    
    public Map<String, Object> getStatistiques() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalComptesRendus", compteRenduRepository.count());
        stats.put("comptesRendusParType", compteRenduRepository.countByType());
        stats.put("totalNotifications", notificationRepository.count());
        stats.put("notificationsNonLues", notificationRepository.countByEstLuFalse());
        return stats;
    }
    
    private CompteRenduDTO convertToCompteRenduDTO(CompteRendu cr) {
        CompteRenduDTO dto = new CompteRenduDTO();
        dto.setId(cr.getId());
        dto.setTitre(cr.getTitre());
        dto.setType(cr.getType());
        dto.setContenu(cr.getContenu());
        dto.setDateEvenement(cr.getDateEvenement());
        dto.setDateCreation(cr.getDateCreation());
        dto.setCreateurId(cr.getCreateurId());
        dto.setFichierUrl(cr.getFichierUrl());
        return dto;
    }
    
    private NotificationDTO convertToNotificationDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        dto.setTitre(notification.getTitre());
        dto.setMessage(notification.getMessage());
        dto.setUserId(notification.getUserId());
        dto.setEstLu(notification.getEstLu());
        dto.setDateCreation(notification.getDateCreation());
        return dto;
    }
}
