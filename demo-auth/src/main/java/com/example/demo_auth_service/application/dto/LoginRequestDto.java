package com.example.demo_auth_service.application.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
