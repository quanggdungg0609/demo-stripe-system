package com.exemple.demo.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for authentication tokens.
 * Contains access token and refresh token received from auth service.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthTokenDto {

    private String accessToken;
    private String refreshToken;
}