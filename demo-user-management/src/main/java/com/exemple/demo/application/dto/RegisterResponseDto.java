package com.exemple.demo.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class RegisterResponseDto {
    private String username;
    private String organizationName;    
    private String firstName;
    private String lastName;
    private String email;
    private String accessToken;
    private String refreshToken;
}
