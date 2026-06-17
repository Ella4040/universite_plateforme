package com.example.admin.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.admin.model.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByTypeDoc(String typeDoc);
    List<Document> findByUserIdCreateur(Long userId);
    List<Document> findByEstPublicTrue();
    
    @Query("SELECT d.typeDoc, COUNT(d) FROM Document d GROUP BY d.typeDoc")
    Map<String, Long> countByTypeDoc();
}