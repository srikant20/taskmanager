package com.practice.project.taskmanager.services;

import com.practice.project.taskmanager.DTOs.AuthResponse;
import com.practice.project.taskmanager.DTOs.LoginRequest;
import com.practice.project.taskmanager.DTOs.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
}
