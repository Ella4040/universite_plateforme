package com.example.formation.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "formations")
@Data
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String code;
    
    private String titre;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "date_debut")
    private LocalDate dateDebut;
    
    @Column(name = "date_fin")
    private LocalDate dateFin;
    
    private String niveau;
    
    private Double montant;
    
    @Column(name = "type_financement")
    private String typeFinancement;
    
    @Column(name = "nb_formes_h")
    private Integer nbFormesH = 0;
    
    @Column(name = "nb_formes_f")
    private Integer nbFormesF = 0;
    
    @Column(name = "duree_mois")
    private Integer dureeMois;
    
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<EmploiTemps> emploisTemps;
    
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<FormateurFormation> formateurs;
}
