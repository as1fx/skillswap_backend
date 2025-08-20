package com.nax.skillswap_backend.dto;

import java.time.LocalDateTime;
import java.util.Set;

import com.nax.skillswap_backend.model.Skill;

public class UserProfileDto {
    private Long id;
    private String username;
    private String email;
    private String bio;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<Skill> skills;
    private Set<Skill> offeredSkills;
    private Set<Skill> desiredSkills;

    // Default constructor
    public UserProfileDto() {}

    // Constructor with all fields
    public UserProfileDto(Long id, String username, String email, String bio, 
                         LocalDateTime createdAt, LocalDateTime updatedAt,
                         Set<Skill> skills, Set<Skill> offeredSkills, Set<Skill> desiredSkills) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.skills = skills;
        this.offeredSkills = offeredSkills;
        this.desiredSkills = desiredSkills;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Set<Skill> getSkills() {
        return skills;
    }

    public void setSkills(Set<Skill> skills) {
        this.skills = skills;
    }

    public Set<Skill> getOfferedSkills() {
        return offeredSkills;
    }

    public void setOfferedSkills(Set<Skill> offeredSkills) {
        this.offeredSkills = offeredSkills;
    }

    public Set<Skill> getDesiredSkills() {
        return desiredSkills;
    }

    public void setDesiredSkills(Set<Skill> desiredSkills) {
        this.desiredSkills = desiredSkills;
    }
}
