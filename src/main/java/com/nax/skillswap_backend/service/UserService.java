package com.nax.skillswap_backend.service;

import com.nax.skillswap_backend.dto.UserProfileDto;
import com.nax.skillswap_backend.exception.BadRequestException;
import com.nax.skillswap_backend.exception.ResourceNotFoundException;
import com.nax.skillswap_backend.model.Skill;
import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAllWithSkills();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findByIdWithSkills(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }

    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {
        return userRepository.findByUsernameWithSkills(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }

    @Transactional(readOnly = true)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    @Transactional
    public User saveUser(User user) {
        // Validate username uniqueness
        userRepository.findByUsername(user.getUsername()).ifPresent(existingUser -> {
            if (!existingUser.getId().equals(user.getId())) {
                throw new BadRequestException("Username already exists");
            }
        });

        // Validate email uniqueness
        userRepository.findByEmail(user.getEmail()).ifPresent(existingUser -> {
            if (!existingUser.getId().equals(user.getId())) {
                throw new BadRequestException("Email already exists");
            }
        });

        // Set timestamps
        LocalDateTime now = LocalDateTime.now();
        if (user.getId() == null) {
            user.setCreatedAt(now);
        }
        user.setUpdatedAt(now);

        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User", "id", id);
        }
        userRepository.deleteById(id);
    }

    @Transactional
    public User updateUser(Long id, UserProfileDto userProfileDto) {
        User user = getUserById(id);

        if(userProfileDto.getUsername() != null) {
            user.setUsername(userProfileDto.getUsername());
        }
        if(userProfileDto.getEmail() != null && !userProfileDto.getEmail().trim().isEmpty()) {
            user.setEmail(userProfileDto.getEmail());
        }
        if(userProfileDto.getBio() != null) {
            user.setBio(userProfileDto.getBio());
        }

        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public Set<Skill> getUserSkills(Long userId) {
        return getUserById(userId).getSkills();
    }
}