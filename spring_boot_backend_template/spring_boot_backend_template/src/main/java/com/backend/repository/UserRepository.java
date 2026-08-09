package com.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (used during login)
    Optional<User> findByEmail(String email);

    // Check if email already exists
    boolean existsByEmail(String email);

    // Check if PAN already exists
    boolean existsByPanNo(String panNo);

    // Check if Aadhaar already exists
    boolean existsByAadharNo(String aadharNo);

    // Check if mobile number already exists
    boolean existsByMobileNo(String mobileNo);
}