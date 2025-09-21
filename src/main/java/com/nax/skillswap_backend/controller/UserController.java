package com.nax.skillswap_backend.controller;

import com.nax.skillswap_backend.dto.ApiResponse;
import com.nax.skillswap_backend.dto.UserProfileDto;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;

import java.util.*;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "${frontend.url}")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            return ResponseEntity.ok(new ApiResponse<>(true, "Users fetched successfully", users));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch users: " + e.getMessage(), null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "User fetched successfully", user));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to fetch user: " + e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<User>> createUser(@RequestBody @Valid User user) {
        try {
            // For security, ensure new users can't be created with admin privileges
            User createdUser = userService.saveUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "User created successfully", createdUser));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to create user: " + e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UserProfileDto userProfileDto,
            Authentication authentication) {

        try {
            // Get authenticated username from the security context
            if (authentication == null || authentication.getName().equals("anonymousUser")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new ApiResponse<>(false, "You must be logged in to update a profile", null));
            }

            String currentUsername = authentication.getName();
            User currentUser = userService.getUserByUsername(currentUsername);

            // Check if the user is trying to update their own profile
            if (!currentUser.getId().equals(id)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(new ApiResponse<>(false, "You don't have permission to update this user profile", null));
            }

            User updatedUser = userService.updateUser(id, userProfileDto);
            return ResponseEntity.ok(new ApiResponse<>(true, "User updated successfully", updatedUser));

        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Failed to update user: " + e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        try {
            // Verify current user has permission to delete this user
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String currentUsername = auth.getName();
            User currentUser = userService.getUserByUsername(currentUsername);
            
            if (!currentUser.getId().equals(id)) {
                throw new BadRequestException("You don't have permission to delete this user");
            }

            userService.deleteUser(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "User deleted successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Failed to delete user: " + e.getMessage(), null));
        }
    }

    @GetMapping("/{id}/skills")
    public ResponseEntity<ApiResponse<Map<String, Set<Skill>>>> getUserSkills(@PathVariable Long id) {
        try {
            // Validate the ID parameter
            if (id == null || id <= 0) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(false, "Invalid user ID provided", null));
            }

            User user = userService.getUserById(id);

            // Make sure skills collections are initialized
            Set<Skill> offeredSkills = user.getOfferedSkills() != null ? user.getOfferedSkills() : new HashSet<>();
            Set<Skill> desiredSkills = user.getDesiredSkills() != null ? user.getDesiredSkills() : new HashSet<>();

            Map<String, Set<Skill>> skillsMap = new HashMap<>();
            skillsMap.put("OFFERED", offeredSkills);
            skillsMap.put("DESIRED", desiredSkills);

            return ResponseEntity.ok(new ApiResponse<>(true, "User skills fetched successfully", skillsMap));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            // Log the exception for debugging
            System.err.println("Error fetching user skills: " + e.getMessage());
            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "Failed to fetch user skills: " + e.getMessage(), null));
        }
    }
}
