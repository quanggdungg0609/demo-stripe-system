package com.example.demo_auth_service.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;

import com.example.demo_auth_service.application.dto.LoginRequestDto;
import com.example.demo_auth_service.application.dto.RegisterRequestDto;
import com.example.demo_auth_service.application.dto.TokensDto;
import com.example.demo_auth_service.application.exception.InactiveAccountException;
import com.example.demo_auth_service.application.exception.InvalidPasswordException;
import com.example.demo_auth_service.application.exception.UserNotFoundException;
import com.example.demo_auth_service.domain.pojo.UserPojo;
import com.example.demo_auth_service.domain.use_case.GetUserAuthInfoUseCase;
import com.example.demo_auth_service.domain.use_case.interfaces.ICheckUsernameUseCase;
import com.example.demo_auth_service.domain.use_case.interfaces.ICreateUserUseCase;
import com.example.demo_auth_service.domain.use_case.interfaces.IGetUserAuthInfoUseCase;
import com.example.demo_auth_service.domain.use_case.interfaces.ISaveTokenUseCase;
import com.example.demo_auth_service.infrastructure.util.JwtUtil;
import com.example.demo_auth_service.infrastructure.util.PasswordUtil;
import com.example.demo_auth_service.domain.pojo.UserAuthInfoPojo.AccountStatus;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtUtil jwtUtil;
    private final PasswordUtil passwordUtil;
    private final ISaveTokenUseCase saveTokenUseCase;
    private final ICreateUserUseCase createUserUseCase;
    private final ICheckUsernameUseCase checkUsernameUseCase;
    private final IGetUserAuthInfoUseCase getUserAuthInfoUseCase;

    private final TransactionalOperator transactionalOperator;

    
    /**
     * Process user registration
     * 
     * @param request The registration request DTO
     * @return A Mono containing the registration response DTO
     */
    public Mono<TokensDto> register(RegisterRequestDto request) {
        
        // Generate access token and refresh token using username and email
        String accessToken = jwtUtil.generateAccessToken(request.getUsername(), request.getEmail(), request.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(request.getUsername(), request.getEmail(), request.getRole());
        
        String hashedRefreshToken = jwtUtil.hashRefreshToken(refreshToken);
        
        Mono<TokensDto> transactionMono = createUserUseCase.execute(request.getUsername(), request.getPassword())
                .flatMap(savedUser -> {
                    return saveTokenUseCase.execute(savedUser.getId(), hashedRefreshToken)
                            .map(savedToken -> TokensDto.builder()
                                    .accessToken(accessToken)
                                    .refreshToken(refreshToken)
                                    .build());
                });
        
        // Apply the transactional operator to the combined operations
        return transactionMono.as(transactionalOperator::transactional);
    }

    /**
     * Process user login
     * 
     * @param request The login request DTO containing username and password
     * @return A Mono containing the tokens response DTO
     */
    public Mono<TokensDto> login(LoginRequestDto request) {
    Mono<TokensDto> transactionMono = checkUsernameUseCase.execute(request.getUsername())
        .switchIfEmpty(Mono.error(new UserNotFoundException("Username not found")))
        .flatMap(user -> 
            getUserAuthInfoUseCase.execute(user.getUsername())
                .switchIfEmpty(Mono.error(new UserNotFoundException("User auth info not found")))
                .flatMap(userAuthInfo -> {
                    // Check if account is active
                    if (userAuthInfo.getAccountStatus() != AccountStatus.ACTIVE) {
                        return Mono.error(new InactiveAccountException("Account is not active"));
                    }
                    
                    // Verify password
                    if (!passwordUtil.verifyPassword(request.getPassword(), user.getPasswordHash())) {
                        return Mono.error(new InvalidPasswordException("Invalid password"));
                    }
                    
                    // Generate tokens
                    String accessToken = jwtUtil.generateAccessToken(
                        userAuthInfo.getUsername(), 
                        userAuthInfo.getEmail(), 
                        userAuthInfo.getAccountType().name()
                    );
                    String refreshToken = jwtUtil.generateRefreshToken(
                        userAuthInfo.getUsername(), 
                        userAuthInfo.getEmail(), 
                        userAuthInfo.getAccountType().name()
                    );
                    
                    String hashedRefreshToken = jwtUtil.hashRefreshToken(refreshToken);
                    log.info("Login success, user: {}", userAuthInfo.getUsername());
                    // Save refresh token and return TokensDto
                    return saveTokenUseCase.execute(user.getId(), hashedRefreshToken)
                        .then(Mono.just(TokensDto.builder()
                            .accessToken(accessToken)
                            .refreshToken(refreshToken)
                            .build()));
                })
        );
    
    return transactionMono.as(transactionalOperator::transactional);
}
}
