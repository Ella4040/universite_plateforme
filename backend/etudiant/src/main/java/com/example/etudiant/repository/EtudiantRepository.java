package com.example.etudiant.repository;

import com.example.etudiant.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByUserId(Long userId);
    Optional<Etudiant> findByIne(String ine);
    boolean existsByIne(String ine);
}