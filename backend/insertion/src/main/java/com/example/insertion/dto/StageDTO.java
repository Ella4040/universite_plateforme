package com.example.insertion.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class StageDTO {
    private Long id;
    private Long etudiantId;
    private String etudiantNom;
    private Long partenaireId;
    private String partenaireNom;
    private String titreStage;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String bilan;
    private Integer note;
}
