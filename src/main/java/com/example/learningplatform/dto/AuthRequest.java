package com.example.learningplatform.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
