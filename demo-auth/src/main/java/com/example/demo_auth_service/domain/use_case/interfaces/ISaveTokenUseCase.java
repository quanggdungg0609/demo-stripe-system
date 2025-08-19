package com.example.demo_auth_service.domain.use_case.interfaces;

import java.util.UUID;

import com.example.demo_auth_service.domain.pojo.RefreshTokenPojo;

import reactor.core.publisher.Mono;

public interface ISaveTokenUseCase {
    Mono<RefreshTokenPojo> execute(UUID userUuid, String tokenHash);
}
