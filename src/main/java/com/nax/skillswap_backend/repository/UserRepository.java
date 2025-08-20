package com.nax.skillswap_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nax.skillswap_backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);
    
    @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.skills LEFT JOIN FETCH u.offeredSkills LEFT JOIN FETCH u.desiredSkills")
    List<User> findAllWithSkills();
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.skills LEFT JOIN FETCH u.offeredSkills LEFT JOIN FETCH u.desiredSkills WHERE u.id = :id")
    Optional<User> findByIdWithSkills(@Param("id") Long id);
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.skills LEFT JOIN FETCH u.offeredSkills LEFT JOIN FETCH u.desiredSkills WHERE u.username = :username")
    Optional<User> findByUsernameWithSkills(@Param("username") String username);
}
