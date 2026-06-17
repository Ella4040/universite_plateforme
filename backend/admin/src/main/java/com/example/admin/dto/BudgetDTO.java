package com.example.admin.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BudgetDTO {
    private Long id;
    private Integer annee;
    private Double montant;
    private String description;
    private String type; // "previsionnel" ou "realise"
    private LocalDate dateDepense;
    private String noteOrientation;
}
