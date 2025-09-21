package com.nax.skillswap_backend.dto;

import java.time.LocalDateTime;
import java.util.Set;

import com.nax.skillswap_backend.model.Skill;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data

public class UserProfileDto {

    @Size(min = 3, max = 50, message = "Username should be between 3 and 50 characters")
    private String username;

    @Email(message = "Emil should be valid")
    private String email;

    @Size(max = 500, message = "Bio should not exceed 500 characters")
    private String bio;

//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
//    private Set<SkillDto> skills;
//    private Set<SkillDto> offeredSkills;
//    private Set<SkillDto> desiredSkills;

}