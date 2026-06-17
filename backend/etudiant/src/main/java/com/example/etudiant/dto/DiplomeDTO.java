package com.example.etudiant.dto;

import lombok.Data;

@Data
public class DiplomeDTO {
    private Long id;
    private String nomDiplome;
    private Integer anneeObtention;
    private String etablissement;
}