package com.example.etudiant.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "etudiants")
@Data
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_id", unique = true)
    private Long userId;
    
    @Column(unique = true, nullable = false)
    private String ine;
    
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;
    
    private String promo;
    
    @Column(name = "annee_debut")
    private Integer anneeDebut;
    
    @Column(name = "annee_sortie")
    private Integer anneeSortie;
    
    private String telephone;
    
    private String adresse;
    
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    private List<Diplome> diplomes;
    
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;
}