package com.exemple.demo.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;

import com.exemple.demo.application.dto.RegisterRequestDto;
import com.exemple.demo.application.dto.RegisterResponseDto;
import com.exemple.demo.domain.entity.User;
import com.exemple.demo.domain.entity.AuthRegisterResponse;
import com.exemple.demo.domain.use_case.implementation.CheckUsernameExistsUseCase;
import com.exemple.demo.domain.use_case.implementation.CreateUserUseCase;
import com.exemple.demo.domain.use_case.implementation.GetTokensUseCase;
// Thêm import mới
import com.exemple.demo.application.dto.AuthInfoResponseDto;
import com.exemple.demo.domain.use_case.implementation.GetAuthInfoUseCase;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Service
@Log4j2
public class UserService {
    @Autowired
    private CreateUserUseCase createUserUseCase;
    @Autowired
    private GetTokensUseCase getTokensUseCase;
    @Autowired
    private TransactionalOperator transactionalOperator;
    @Autowired
    private CheckUsernameExistsUseCase checkUsernameExistsUseCase;
    
    /**
     * Creates a new user from the registration request, then gets authentication tokens.
     * First saves the user information, then uses the user's UUID to get tokens from auth service.
     * The entire operation is wrapped in a transaction to ensure atomicity.
     * 
     * @param registerRequest the registration request containing user information
     * @return Mono<RegisterResponseDto> the response containing user info and authentication tokens
     */
    public Mono<RegisterResponseDto> createUser(RegisterRequestDto registerRequest) {
        Mono<User> createUserMono = createUserUseCase.execute(
            registerRequest.getUsername(),
            registerRequest.getFirstName(),
            registerRequest.getLastName(),
            registerRequest.getEmail(),
            registerRequest.getPassword(),
            registerRequest.getOrganizationName()
        );
        
        Mono<RegisterResponseDto> resultMono = createUserMono.flatMap(user -> {
            return getTokensUseCase.execute(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getAccountType().name(),
                registerRequest.getPassword()
            )
            .map(tokenResponse -> mapToRegisterResponse(user, tokenResponse))
            .onErrorResume(error -> {
                log.error("Error calling auth service: {}", error.getMessage());
                return Mono.error(new RuntimeException("Failed to register with auth service: " + error.getMessage()));
            });
        });
        
        return transactionalOperator.transactional(resultMono);
    }
    

    public Mono<Boolean> checkUsernameExists(String username) {
        log.debug("Service: Checking if username exists: {}", username);
        return checkUsernameExistsUseCase.execute(username);
    }

    /**
     * Maps user entity and auth response to register response DTO
     * 
     * @param user the user entity
     * @param tokenResponse the authentication response containing tokens
     * @return RegisterResponseDto containing user info and tokens
     */
    private RegisterResponseDto mapToRegisterResponse(User user, AuthRegisterResponse tokenResponse) {
        return RegisterResponseDto.builder()
            .username(user.getUsername())
            .email(user.getEmail())
            .firstName(user.getFirstName())
            .lastName(user.getLastName())
            .organizationName(user.getOrganizationName())
            .accessToken(tokenResponse.getAccessToken())
            .refreshToken(tokenResponse.getRefreshToken())
            .build();
    }
    
    // Thêm vào class UserService
    @Autowired
    private GetAuthInfoUseCase getAuthInfoUseCase;
    
    /**
     * Gets authentication information for a user by username
     * 
     * @param username the username to look up
     * @return Mono<AuthInfoResponseDto> containing authentication information
     */
    public Mono<AuthInfoResponseDto> getAuthInfo(String username) {
        log.debug("Service: Getting auth info for username: {}", username);
        return getAuthInfoUseCase.execute(username)
            .map(user -> AuthInfoResponseDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .accountType(user.getAccountType())
                .accountStatus(user.getStatus())
                .build());
    }
}
