package com.example.communication.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationDTO {
    private Long id;
    private String titre;
    private String message;
    private Long userId;
    private Boolean estLu;
    private LocalDateTime dateCreation;
}