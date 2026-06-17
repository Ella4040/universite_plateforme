package com.example.formation.repository;

import com.example.formation.model.EmploiTemps;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmploiTempsRepository extends JpaRepository<EmploiTemps, Long> {
    List<EmploiTemps> findByFormationId(Long formationId);
    List<EmploiTemps> findByFormateurId(Long formateurId);
}