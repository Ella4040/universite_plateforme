package com.example.formation.repository;

import com.example.formation.model.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    Optional<Formation> findByCode(String code);
    List<Formation> findByNiveau(String niveau);
    List<Formation> findByDateDebutBetween(LocalDate start, LocalDate end);
}