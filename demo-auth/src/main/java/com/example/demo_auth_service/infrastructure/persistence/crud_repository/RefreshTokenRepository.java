package com.example.demo_auth_service.infrastructure.persistence.crud_repository;

import java.util.UUID;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

import com.example.demo_auth_service.infrastructure.persistence.entity.RefreshToken;

import reactor.core.publisher.Mono;

@Repository
public interface RefreshTokenRepository extends R2dbcRepository<RefreshToken, UUID> {
    Mono<RefreshToken> findByUserUuid(UUID userUuid);
    Mono<RefreshToken> findByTokenHash(String tokenHash);
}