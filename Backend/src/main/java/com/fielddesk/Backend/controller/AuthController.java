package com.fielddesk.Backend.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fielddesk.Backend.model.User;
import com.fielddesk.Backend.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return Map.of("message", "Email already exists");
        }
        userRepository.save(user);
        return Map.of("message", "User registered successfully", "name", user.getName());
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isEmpty()) {
            return Map.of("message", "User not found");
        }
        User found = existing.get();
        if (!found.getPassword().equals(user.getPassword())) {
            return Map.of("message", "Wrong password");
        }
        return Map.of("message", "Login successful", "name", found.getName(), "email", found.getEmail(), "role", found.getRole());
    }
}