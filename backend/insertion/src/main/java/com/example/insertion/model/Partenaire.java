package com.example.insertion.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "partenaires")
@Data
public class Partenaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    
    @Column(name = "secteur_activite")
    private String secteurActivite;
    
    @Column(name = "contact_nom")
    private String contactNom;
    
    @Column(name = "contact_email")
    private String contactEmail;
    
    @Column(name = "contact_telephone")
    private String contactTelephone;
    
    private String adresse;
    
    @Column(name = "date_convention")
    private LocalDate dateConvention;
    
    @OneToMany(mappedBy = "partenaire", cascade = CascadeType.ALL)
    private List<Stage> stages;
}