package com.example.insertion.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "stages")
@Data
public class Stage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "etudiant_id")
    private Long etudiantId;
    
    @ManyToOne
    @JoinColumn(name = "partenaire_id")
    private Partenaire partenaire;
    
    @Column(name = "titre_stage")
    private String titreStage;
    
    @Column(name = "date_debut")
    private LocalDate dateDebut;
    
    @Column(name = "date_fin")
    private LocalDate dateFin;
    
    private String bilan;
    
    private Integer note;
}