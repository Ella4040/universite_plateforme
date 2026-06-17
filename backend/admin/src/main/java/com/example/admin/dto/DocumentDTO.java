package com.example.admin.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class DocumentDTO {
    private Long id;
    private String titre;
    private String typeDoc;
    private String contenu;
    private String fichierUrl;
    private LocalDate dateCreation;
    private Long userIdCreateur;
    private Boolean estPublic;
}