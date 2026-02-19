package com.practice.project.taskmanager.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private Long id;
    private String username;
    private String email;
    private String message;

//    private String accessToken;
//    private String refreshToken;
//    private String tokenType = "Bearer";
//
//    public AuthResponse(Long id, String username, String email, String msg) {
//    }
}
