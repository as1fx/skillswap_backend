package com.nax.skillswap_backend.service;

import com.nax.skillswap_backend.dto.SkillRequest;
import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.repository.SkillRepository;
import com.nax.skillswap_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional  // Using Spring's @Transactional
public class UserSkillService {

    @Autowired
    private SkillService skillService;
    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    public Set<Skill> getUserSkills(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        // Initialize the collection to ensure it's loaded
        user.getSkills().size();
        return user.getSkills();
    }

    @Transactional
    public Skill addSkillToUser(Long userId, SkillRequest request) {
        if (request.getSkillId() == null) {
            throw new BadRequestException("Skill ID is required");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Skill skill = skillRepository.findById(request.getSkillId())
            .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", request.getSkillId()));

        // Check if skill already exists
        if (user.getSkills().stream().anyMatch(s -> s.getId().equals(skill.getId()))) {
            throw new BadRequestException("Skill already added to user");
        }

        user.getSkills().add(skill);
        userRepository.save(user);

        return skill;
    }

    @Transactional
    public void removeSkillFromUser(Long userId, Long skillId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // Check if user has the skill before removing
        boolean skillRemoved = user.getSkills().removeIf(skill -> skill.getId().equals(skillId));
        if (!skillRemoved) {
            throw new ResourceNotFoundException("Skill", "id", skillId);
        }

        userRepository.save(user);
    }

    @Transactional
    public Skill updateUserSkill(Long userId, Long oldSkillId, SkillRequest request) {
        if (request.getSkillId() == null) {
            throw new BadRequestException("New skill ID is required");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // Verify old skill exists
        if (user.getSkills().stream().noneMatch(s -> s.getId().equals(oldSkillId))) {
            throw new ResourceNotFoundException("Skill", "id", oldSkillId);
        }

        // Get new skill
        Skill newSkill = skillRepository.findById(request.getSkillId())
            .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", request.getSkillId()));

        // Remove old skill and add new one
        user.getSkills().removeIf(skill -> skill.getId().equals(oldSkillId));
        user.getSkills().add(newSkill);

        userRepository.save(user);
        return newSkill;
    }
}
