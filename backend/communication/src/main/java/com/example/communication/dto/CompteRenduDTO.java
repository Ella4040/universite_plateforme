package com.example.communication.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CompteRenduDTO {
    private Long id;
    private String titre;
    private String type;
    private String contenu;
    private LocalDateTime dateEvenement;
    private LocalDateTime dateCreation;
    private Long createurId;
    private String fichierUrl;
}
