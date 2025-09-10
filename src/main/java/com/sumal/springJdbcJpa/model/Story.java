package com.sumal.springJdbcJpa.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Story {
    private UUID id;
    private String title;
    private String body;
    private String status;
    private String uploadedBy;
    private LocalDateTime createdAt;
}
