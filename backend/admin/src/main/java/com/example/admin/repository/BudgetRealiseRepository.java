package com.example.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.admin.model.BudgetRealise;

@Repository
public interface BudgetRealiseRepository extends JpaRepository<BudgetRealise, Long> {
    List<BudgetRealise> findByAnnee(Integer annee);
    
    @Query("SELECT SUM(b.montant) FROM BudgetRealise b")
    Double sumMontant();
}
