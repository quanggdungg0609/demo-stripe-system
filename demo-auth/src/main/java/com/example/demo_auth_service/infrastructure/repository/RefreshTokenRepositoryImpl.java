package com.example.demo_auth_service.infrastructure.repository;

import com.example.demo_auth_service.domain.pojo.RefreshTokenPojo;
import com.example.demo_auth_service.domain.repository.IRefreshTokenRepository;
import com.example.demo_auth_service.infrastructure.persistence.crud_repository.RefreshTokenRepository;
import com.example.demo_auth_service.infrastructure.persistence.entity.RefreshToken;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RefreshTokenRepositoryImpl implements IRefreshTokenRepository {

    private final RefreshTokenRepository refreshTokenRepository;
    
    @Override
    public Mono<RefreshTokenPojo> save(RefreshTokenPojo refreshTokenPojo) {
        RefreshToken entity = RefreshToken.builder()
                .tokenHash(refreshTokenPojo.getTokenHash())
                .userUuid(refreshTokenPojo.getUserUuid())
                .userAgent(refreshTokenPojo.getUserAgent())
                .build();
        
        return refreshTokenRepository.save(entity)
                .map(savedEntity -> RefreshTokenPojo.builder()
                        .id(savedEntity.getId())
                        .userUuid(savedEntity.getUserUuid())
                        .tokenHash(savedEntity.getTokenHash())
                        .userAgent(savedEntity.getUserAgent())
                        .build());
    }
}