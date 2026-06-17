package com.example.etudiant.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "inscriptions")
@Data
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;
    
    @Column(name = "formation_id")
    private Long formationId;
    
    @Column(name = "annee_academique")
    private String anneeAcademique;
    
    @Column(name = "date_inscription")
    private LocalDate dateInscription;
    
    private String statut;
    
    @PrePersist
    protected void onCreate() {
        dateInscription = LocalDate.now();
        statut = "en_cours";
    }
}
