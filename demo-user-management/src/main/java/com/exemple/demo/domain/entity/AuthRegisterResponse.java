package com.exemple.demo.domain.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthRegisterResponse {
    private String accessToken;
    private String refreshToken;
}
