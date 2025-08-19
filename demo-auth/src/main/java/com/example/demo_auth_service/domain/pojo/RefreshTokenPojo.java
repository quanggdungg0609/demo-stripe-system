package com.example.demo_auth_service.domain.pojo;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefreshTokenPojo {
    private UUID id;
    private String tokenHash;
    private UUID userUuid;
    private String userAgent;
}