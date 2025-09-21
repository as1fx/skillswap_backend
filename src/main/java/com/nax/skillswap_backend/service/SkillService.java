package com.nax.skillswap_backend.service;

import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;


    @Transactional(readOnly = true)
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Skill> getSkillByName(String name) {
        return skillRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<Skill> getSkillsByCategory(String category) {
        return skillRepository.findByCategory(category);
    }

    @Transactional
    public Skill createSkill(Skill skill) {

        if (skillRepository.findByName(skill.getName()).isPresent()) {
            throw new IllegalArgumentException("Skill with this name already exists");
        }

        skill.setCreatedAt(LocalDateTime.now());
        skill.setUpdatedAt(LocalDateTime.now());
        return skillRepository.save(skill);
    }


    @Transactional
    public Skill updateSkill(Long id, Skill skillDetails) {
        return skillRepository.findById(id)
                .map(existingSkill -> {
                    existingSkill.setName(skillDetails.getName());
                    existingSkill.setCategory(skillDetails.getCategory());
                    existingSkill.setDescription(skillDetails.getDescription());

                    existingSkill.setUpdatedAt(LocalDateTime.now());
                    return skillRepository.save(existingSkill);
                })
                .orElseThrow(() -> new RuntimeException("Skill not found"));
    }

    @Transactional
    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        return skillRepository.findAllCategories();
    }
}
