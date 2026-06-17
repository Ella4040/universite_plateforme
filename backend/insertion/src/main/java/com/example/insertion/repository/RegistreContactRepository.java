package com.example.insertion.repository;

import com.example.insertion.model.RegistreContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistreContactRepository extends JpaRepository<RegistreContact, Long> {
    List<RegistreContact> findByEtudiantIdOrderByDateContactDesc(Long etudiantId);
}
