package com.example.communication.repository;

import com.example.communication.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserIdOrderByDateCreationDesc(Long userId);
    List<Notification> findByUserIdAndEstLuFalseOrderByDateCreationDesc(Long userId);
    long countByEstLuFalse();
}