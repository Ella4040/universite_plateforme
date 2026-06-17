package com.example.formation.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "emplois_temps")
@Data
public class EmploiTemps {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
    
    @Column(name = "formateur_id")
    private Long formateurId;
    
    @Column(name = "intitule_cours")
    private String intituleCours;
    
    private String salle;
    
    @Column(name = "date_heure_debut")
    private LocalDateTime dateHeureDebut;
    
    @Column(name = "duree_heures")
    private Integer dureeHeures;
    
    @Column(name = "type_cours")
    private String typeCours;
}