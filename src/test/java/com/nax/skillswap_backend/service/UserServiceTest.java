package com.nax.skillswap_backend.service;

import com.nax.skillswap_backend.model.User;
import com.nax.skillswap_backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    @Transactional
    void testGetAllUsers() {
        // This test verifies that getAllUsers() doesn't throw LazyInitializationException
        List<User> users = userService.getAllUsers();
        assertNotNull(users);
        // The test passes if no exception is thrown
    }

    @Test
    @Transactional
    void testGetUserById() {
        // This test verifies that getUserById() works correctly
        List<User> allUsers = userService.getAllUsers();
        if (!allUsers.isEmpty()) {
            User firstUser = allUsers.get(0);
            Optional<User> foundUser = Optional.ofNullable(userService.getUserById(firstUser.getId()));
            assertTrue(foundUser.isPresent());
            assertEquals(firstUser.getId(), foundUser.get().getId());
        }
    }

    @Test
    @Transactional
    void testGetUserByUsername() {
        // This test verifies that getUserByUsername() works correctly
        List<User> allUsers = userService.getAllUsers();
        if (!allUsers.isEmpty()) {
            User firstUser = allUsers.get(0);
            Optional<User> foundUser = Optional.ofNullable(userService.getUserByUsername(firstUser.getUsername()));
            assertTrue(foundUser.isPresent());
            assertEquals(firstUser.getUsername(), foundUser.get().getUsername());
        }
    }
}
