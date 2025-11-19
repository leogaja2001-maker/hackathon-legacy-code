package com.banking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.banking.dao.UserDAO;
import com.banking.model.User;

@RestController
public class RegisterController {

    private final UserDAO userDAO;

    public RegisterController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @GetMapping("/register")
    public ResponseEntity<String> showRegisterForm() {
        return ResponseEntity.ok("register"); // Replace "register" with the actual Thymeleaf template name
    }

    @PostMapping("/register")
    public ResponseEntity<String> processRegistration(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email,
            @RequestParam String fullName) {

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            email == null || email.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("All fields are required");
        }

        if (userDAO.existsByUsername(username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists");
        }

        User user = new User(username, password, email, fullName);
        User saved = userDAO.save(user);

        if (saved != null && saved.getId() > 0) {
            return ResponseEntity.status(HttpStatus.FOUND).body("redirect:/login"); // Replace "/login" with the actual login page URL
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Registration failed. Please try again.");
        }
    }
}