package com.practice.project.taskmanager.services;

import com.practice.project.taskmanager.DTOs.AuthResponse;
import com.practice.project.taskmanager.DTOs.RegisterRequest;
import com.practice.project.taskmanager.entities.User;
import com.practice.project.taskmanager.exceptions.UserAlreadyExistsException;
import com.practice.project.taskmanager.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public AuthResponse register(RegisterRequest request) {
        if(userRepository.existsByUsername(request.getUsername())){
            throw new UserAlreadyExistsException("Username already Exists.");
        }
        if(userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistsException("Email id already registered.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User saved = userRepository.save(user);
        return new AuthResponse(saved.getId(), saved.getUsername(), saved.getEmail(), "Registration Successfully Completed.");
    }
}
