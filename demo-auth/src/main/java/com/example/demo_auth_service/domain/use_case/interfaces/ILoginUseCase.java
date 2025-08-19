package com.example.demo_auth_service.domain.use_case.interfaces;

import com.example.demo_auth_service.application.dto.TokensDto;

import reactor.core.publisher.Mono;

public interface ILoginUseCase {
    Mono<TokensDto> execute(String username, String password);    
}
