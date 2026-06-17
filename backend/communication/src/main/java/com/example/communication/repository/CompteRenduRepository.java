package com.example.communication.repository;

import com.example.communication.model.CompteRendu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public interface CompteRenduRepository extends JpaRepository<CompteRendu, Long> {
    List<CompteRendu> findAllByOrderByDateEvenementDesc();
    List<CompteRendu> findByTypeOrderByDateEvenementDesc(String type);
    
    @Query("SELECT c.type, COUNT(c) FROM CompteRendu c GROUP BY c.type")
    Map<String, Long> countByType();
}
