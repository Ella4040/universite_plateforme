package com.example.communication.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "comptes_rendus")
@Data
public class CompteRendu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titre;
    
    private String type;
    
    @Column(columnDefinition = "TEXT")
    private String contenu;
    
    @Column(name = "date_evenement")
    private LocalDateTime dateEvenement;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    
    @Column(name = "createur_id")
    private Long createurId;
    
    @Column(name = "fichier_url")
    private String fichierUrl;
    
    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
    }
}
