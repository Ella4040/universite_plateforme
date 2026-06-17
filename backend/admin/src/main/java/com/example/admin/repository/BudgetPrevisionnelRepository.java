package com.example.admin.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.admin.model.BudgetPrevisionnel;

@Repository
public interface BudgetPrevisionnelRepository extends JpaRepository<BudgetPrevisionnel, Long> {
    List<BudgetPrevisionnel> findByAnnee(Integer annee);
    Optional<BudgetPrevisionnel> findTopByOrderByAnneeDesc();
    
    @Query("SELECT SUM(b.montantTotal) FROM BudgetPrevisionnel b")
    Double sumMontantTotal();
}
