package com.banking.dao;

import com.banking.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface UserDAO extends JpaRepository<User, Integer> {

    // Register new user
    // save(User) is provided by JpaRepository

    // Validate user login with pagination
    @Query("SELECT u FROM User u WHERE u.username = ?1 AND u.password = ?2")
    Page<User> validateUser(String username, String password, Pageable pageable);

    //add validate user without pagination
    @Query("SELECT u FROM User u WHERE u.username = ?1 AND u.password = ?2")
    User validateUser(String username, String password);

    // Check if username exists
    boolean existsByUsername(String username);

    // Use JpaRepository#save for registration
}