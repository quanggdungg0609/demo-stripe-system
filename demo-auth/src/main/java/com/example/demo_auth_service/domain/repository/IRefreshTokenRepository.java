package com.example.demo_auth_service.domain.repository;

import com.example.demo_auth_service.domain.pojo.RefreshTokenPojo;

import reactor.core.publisher.Mono;

public interface IRefreshTokenRepository {
    Mono<RefreshTokenPojo> save(RefreshTokenPojo refreshTokenPojo);
}