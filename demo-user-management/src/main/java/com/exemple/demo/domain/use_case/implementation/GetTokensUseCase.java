package com.exemple.demo.domain.use_case.implementation;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.exemple.demo.application.exception.AuthenticationException;
import com.exemple.demo.domain.entity.AuthRegisterRequest;
import com.exemple.demo.domain.entity.AuthRegisterResponse;
import com.exemple.demo.domain.use_case.interfaces.IGetTokensUseCase;
import com.exemple.demo.infrastructure.http_client.AuthHttpClient;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class GetTokensUseCase implements IGetTokensUseCase {
    @Autowired
    private AuthHttpClient authHttpClient;

    /**
     * Executes the token generation process for a user
     * 
     * @param userUuid The UUID of the user
     * @param username The username of the user
     * @param email The email of the user
     * @param role The role of the user
     * @param password The password of the user
     * @return Mono<AuthRegisterResponse> containing access and refresh tokens
     * @throws AuthenticationException if token generation fails
     */
    @Override
    public Mono<AuthRegisterResponse> execute(UUID userUuid, String username, String email, String role, String password) {
        AuthRegisterRequest authRegisterRequest = AuthRegisterRequest.builder()
            .userUuid(userUuid.toString())
            .username(username)
            .email(email)
            .password(password)
            .role(role)
            .build();
            
        return authHttpClient.register(authRegisterRequest);
    }
}
