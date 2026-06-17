package com.example.insertion.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "registre_contacts")
@Data
public class RegistreContact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "etudiant_id")
    private Long etudiantId;
    
    @Column(name = "date_contact")
    private LocalDateTime dateContact;
    
    private String type;
    
    private String notes;
    
    @Column(name = "prochaine_action")
    private String prochaineAction;
}