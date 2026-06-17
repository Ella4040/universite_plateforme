package com.example.insertion.dto;

import lombok.Data;
import java.util.Map;

@Data
public class StatistiquesInsertionDTO {
    private Long totalStages;
    private Long stagesAvecBilan;
    private Long versAutoEmploi;
    private Long versEmploiSalarie;
    private Double tauxInsertion;
    private Map<String, Long> stagesParSecteur;
    private Map<String, Long> topPartenaires;
}
