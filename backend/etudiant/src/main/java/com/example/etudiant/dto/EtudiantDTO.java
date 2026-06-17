package com.example.etudiant.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class EtudiantDTO {
    private Long id;
    private Long userId;
    private String ine;
    private LocalDate dateNaissance;
    private String promo;
    private Integer anneeDebut;
    private Integer anneeSortie;
    private String telephone;
    private String adresse;
    private List<DiplomeDTO> diplomes;
    private List<InscriptionDTO> inscriptions;
}
