package com.example.admin.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PersonnelDTO {
    private Long id;
    private Long userId;
    private String matricule;
    private String fonction;
    private String departement;
    private LocalDate dateEmbauche;
    private Double salaire;
    private String statut;
    private String nom;
    private String prenom;
    private String email;
}
