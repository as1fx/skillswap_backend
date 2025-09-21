package com.nax.skillswap_backend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SkillDto {
    private Long id;
    private String name;
    private String category;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
