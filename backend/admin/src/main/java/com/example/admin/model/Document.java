package com.example.admin.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "documents")
@Data
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titre;
    
    @Column(name = "type_doc")
    private String typeDoc;
    
    @Column(columnDefinition = "TEXT")
    private String contenu;
    
    @Column(name = "fichier_url")
    private String fichierUrl;
    
    @Column(name = "date_creation")
    private LocalDate dateCreation;
    
    @Column(name = "user_id_createur")
    private Long userIdCreateur;
    
    @Column(name = "est_public")
    private Boolean estPublic = false;
    
    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDate.now();
    }
}
