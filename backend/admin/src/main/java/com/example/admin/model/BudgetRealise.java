package com.example.admin.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "budget_realise")
@Data
public class BudgetRealise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Integer annee;
    
    @Column(name = "description_depense", columnDefinition = "TEXT")
    private String descriptionDepense;
    
    private Double montant;
    
    @Column(name = "date_depense")
    private LocalDate dateDepense;
}