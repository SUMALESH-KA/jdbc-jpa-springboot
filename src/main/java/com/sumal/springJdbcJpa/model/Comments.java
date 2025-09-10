package com.sumal.springJdbcJpa.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Setter
@Getter
public class Comments {
    private UUID id;
    private UUID storyId;
    private String comment;
    private UUID commentedBy;
    private LocalDateTime createdAt;
}
