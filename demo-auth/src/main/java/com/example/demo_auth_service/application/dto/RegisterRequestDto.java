package com.example.demo_auth_service.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterRequestDto {
    @NotBlank(message = "userUuid is required")
    private String userUuid;
    @NotBlank(message = "username is required")
    private String username;
    @NotBlank(message = "email is required")
    private String email;
    @NotBlank(message = "role is required")
    private String role;
    @NotBlank(message = "password is required")
    private String password;
}
