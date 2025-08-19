package com.example.demo_auth_service.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TokensDto {
    private String accessToken;
    private String refreshToken;
}
