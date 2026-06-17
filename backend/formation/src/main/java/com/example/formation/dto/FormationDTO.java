package com.example.formation.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class FormationDTO {
    private Long id;
    private String code;
    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String niveau;
    private Double montant;
    private String typeFinancement;
    private Integer nbFormesH;
    private Integer nbFormesF;
    private Integer dureeMois;
}
