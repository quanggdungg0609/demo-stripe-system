package com.exemple.demo.infrastructure.http_client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;


import com.exemple.demo.domain.entity.AuthRegisterRequest;
import com.exemple.demo.domain.entity.AuthRegisterResponse;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

/**
 * Client for communicating with the authentication service
 * Handles registration and authentication requests
 */
@Log4j2
@Component
public class AuthHttpClient {
    private final WebClient authWebClient;
    
    @Value("${auth-service.endpoints.register}")
    private String registerEndpoint;

    /**
     * Creates a new AuthHttpClient with the provided WebClient
     * 
     * @param authWebClient WebClient configured for auth service
     */
    public AuthHttpClient(WebClient authWebClient) {
        this.authWebClient = authWebClient;
    }
    
    /**
     * Registers a new user with the auth service
     * Includes error handling for WebClient exceptions
     * 
     * @param registerRequest the registration request data
     * @return Mono<AuthRegisterResponse> containing access and refresh tokens
     */
    public Mono<AuthRegisterResponse> register(AuthRegisterRequest registerRequest) {
        return authWebClient.post()
                .uri(registerEndpoint)
                .bodyValue(registerRequest)
                .retrieve()
                .bodyToMono(AuthRegisterResponse.class)
                .doOnError(error -> {
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException wcError = (WebClientResponseException) error;
                        log.error("Auth service error: {} - {}", wcError.getStatusCode(), wcError.getResponseBodyAsString());
                    } else {
                        log.error("Error calling auth service: {}", error.getMessage());
                    }
                });
    }
}
