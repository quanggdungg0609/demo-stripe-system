package com.example.demo_auth_service.domain.use_case;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.example.demo_auth_service.domain.pojo.RefreshTokenPojo;
import com.example.demo_auth_service.domain.repository.IRefreshTokenRepository;
import com.example.demo_auth_service.domain.use_case.interfaces.ISaveTokenUseCase;

import reactor.core.publisher.Mono;

@Component
public class SaveTokenUseCase implements ISaveTokenUseCase{

    private final IRefreshTokenRepository refreshTokenRepository;
    
    public SaveTokenUseCase(IRefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }
    
    /**
     * Execute the register use case
     * 
     * @param username The username of the user
     * @param email The email of the user
     * @param tokenHash The hashed refresh token
     * @param userAgent The user agent string from the request
     * @return A Mono containing the saved refresh token
     */
    public Mono<RefreshTokenPojo> execute(UUID userUuid, String tokenHash) {
        RefreshTokenPojo refreshTokenPojo = RefreshTokenPojo.builder()
                .userUuid(userUuid)
                .tokenHash(tokenHash)
                .userAgent(null)
                .build();
        
        return refreshTokenRepository.save(refreshTokenPojo);
    }
}