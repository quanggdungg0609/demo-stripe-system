package com.exemple.demo.domain.use_case.interfaces;

import java.util.UUID;

import com.exemple.demo.domain.entity.AuthRegisterRequest;
import com.exemple.demo.domain.entity.AuthRegisterResponse;

import reactor.core.publisher.Mono;

public interface IGetTokensUseCase {
    Mono<AuthRegisterResponse> execute(UUID userUuid, String username, String email, String role,String password);
}
