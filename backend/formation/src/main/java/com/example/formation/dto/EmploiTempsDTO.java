package com.example.formation.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmploiTempsDTO {
    private Long id;
    private Long formationId;
    private Long formateurId;
    private String intituleCours;
    private String salle;
    private LocalDateTime dateHeureDebut;
    private Integer dureeHeures;
    private String typeCours;
}
