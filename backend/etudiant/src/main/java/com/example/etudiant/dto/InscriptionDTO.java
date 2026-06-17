package com.example.etudiant.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class InscriptionDTO {
    private Long id;
    private Long formationId;
    private String formationNom;
    private String anneeAcademique;
    private LocalDate dateInscription;
    private String statut;
}