package com.nax.skillswap_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "skills")
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String description;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @ManyToMany(mappedBy = "skills")
    @JsonIgnore  // Changed from @JsonBackReference to @JsonIgnore to prevent serialization issues
    private Set<User> users = new HashSet<>();
    @ManyToMany(mappedBy = "offeredSkills")
    @JsonIgnore
    private Set<User> usersWithOfferedSkills = new HashSet<>();
    @ManyToMany(mappedBy = "desiredSkills")
    @JsonIgnore
    private Set<User> usersWithDesiredSkills = new HashSet<>();

    public Skill(Long id, String name, String category, String description, LocalDateTime createdAt, LocalDateTime updatedAt, Set<User> users, Set<User> usersWithOfferedSkills, Set<User> usersWithDesiredSkills) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.users = users;
        this.usersWithOfferedSkills = usersWithOfferedSkills;
        this.usersWithDesiredSkills = usersWithDesiredSkills;
    }

    public Skill() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public Set<User> getUsersWithOfferedSkills() {
        return usersWithOfferedSkills;
    }

    public void setUsersWithOfferedSkills(Set<User> usersWithOfferedSkills) {
        this.usersWithOfferedSkills = usersWithOfferedSkills;
    }

    public Set<User> getUsersWithDesiredSkills() {
        return usersWithDesiredSkills;
    }

    public void setUsersWithDesiredSkills(Set<User> usersWithDesiredSkills) {
        this.usersWithDesiredSkills = usersWithDesiredSkills;
    }
}