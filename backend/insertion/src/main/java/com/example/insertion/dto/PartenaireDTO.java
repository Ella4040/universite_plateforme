package com.example.insertion.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PartenaireDTO {
    private Long id;
    private String nom;
    private String secteurActivite;
    private String contactNom;
    private String contactEmail;
    private String contactTelephone;
    private String adresse;
    private LocalDate dateConvention;
}
