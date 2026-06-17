package com.example.formation.repository;

import com.example.formation.model.FormateurFormation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FormateurFormationRepository extends JpaRepository<FormateurFormation, Long> {
    List<FormateurFormation> findByFormationId(Long formationId);
    List<FormateurFormation> findByFormateurId(Long formateurId);
}