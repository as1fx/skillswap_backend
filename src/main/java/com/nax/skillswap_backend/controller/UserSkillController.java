package com.nax.skillswap_backend.controller;

import com.nax.skillswap_backend.dto.ApiResponse;
import com.nax.skillswap_backend.dto.SkillRequest;
import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.service.UserSkillService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "${frontend.url}")
public class UserSkillController {
    private final UserSkillService userSkillService;

    public UserSkillController(UserSkillService userSkillService) {
        this.userSkillService = userSkillService;
    }

    @GetMapping("/users/{userId}/skills/details")
    public ResponseEntity<ApiResponse<Set<Skill>>> getUserSkills(@PathVariable Long userId) {
        try {
            Set<Skill> skillsData = userSkillService.getUserSkills(userId);
            return ResponseEntity.ok(new ApiResponse<>(true, "Skills Fetched Successfully", skillsData));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Failed to fetch skills: " + e.getMessage(), null));
        }
    }

    @PostMapping("/users/{userId}/skills")
    public ResponseEntity<ApiResponse<Skill>> addSkillToUser(@PathVariable Long userId, @RequestBody SkillRequest request) {
        try {
            Skill addedSkill = userSkillService.addSkillToUser(userId, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Skill added successfully", addedSkill));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Failed to add skill: " + e.getMessage(), null));
        }
    }

    @DeleteMapping("/users/{userId}/skills/{skillId}")
    public ResponseEntity<ApiResponse<Void>> removeSkillFromUser(@PathVariable Long userId, @PathVariable Long skillId) {
        try {
            userSkillService.removeSkillFromUser(userId, skillId);
            return ResponseEntity.ok(new ApiResponse<>(true, "Skill removed successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Failed to remove skill: " + e.getMessage(), null));
        }
    }

    @PutMapping("/users/{userId}/skills/{skillId}")
    public ResponseEntity<ApiResponse<Skill>> updateUserSkill(
            @PathVariable Long userId,
            @PathVariable Long skillId,
            @RequestBody SkillRequest request) {
        try {
            Skill updatedSkill = userSkillService.updateUserSkill(userId, skillId, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "Skill updated successfully", updatedSkill));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to update skill: " + e.getMessage(), null));
        }
    }

}