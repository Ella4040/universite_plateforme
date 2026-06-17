package com.example.etudiant.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "diplomes")
@Data
public class Diplome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;
    
    @Column(name = "nom_diplome")
    private String nomDiplome;
    
    @Column(name = "annee_obtention")
    private Integer anneeObtention;
    
    private String etablissement;
}