package com.example.demo_auth_service.application.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.example.demo_auth_service.application.dto.LoginRequestDto;
import com.example.demo_auth_service.application.dto.RegisterRequestDto;
import com.example.demo_auth_service.application.dto.TokensDto;
import com.example.demo_auth_service.application.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;
    
    /**
     * Handle registration request from client
     * 
     * @param entity The registration request DTO
     * @param request The server HTTP request
     * @return A server response containing access and refresh tokens
     */
    @PostMapping("/register")
    public Mono<TokensDto> register(@RequestBody @Valid RegisterRequestDto entity) {
        return authService.register(entity);
    }


    @PostMapping("/login")
    public Mono<TokensDto> login(@RequestBody @Valid LoginRequestDto dto) {
        return authService.login(dto);
    }

}
