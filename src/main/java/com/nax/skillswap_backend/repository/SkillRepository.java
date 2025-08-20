package com.nax.skillswap_backend.repository;

import com.nax.skillswap_backend.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByNameContainingIgnoreCase(String name);
    
    Optional<Skill> findByName(String name);

    List<Skill> findByCategory(String category);
    
    @Query("SELECT DISTINCT s.category FROM Skill s WHERE s.category IS NOT NULL")
    List<String> findAllCategories();

}