package com.exemple.demo.application.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemple.demo.application.dto.AuthInfoResponseDto;
import com.exemple.demo.application.dto.RegisterRequestDto;
import com.exemple.demo.application.dto.RegisterResponseDto;
import com.exemple.demo.application.service.UserService;

import jakarta.validation.Valid;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestParam;


/**
 * Users reactive controller for testing basic API functionality
 * Provides simple reactive endpoints for user-related operations
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
public class UsersController {
    @Autowired
    private UserService userService;
    
    /**
     * Registers a new user and returns authentication tokens
     * 
     * @param registerReqDTO the registration request containing user information
     * @return Mono<ResponseEntity<RegisterResponseDto>> the response containing user info and authentication tokens
     */
    @PostMapping("/register")
    public Mono<ResponseEntity<RegisterResponseDto>> hello(@RequestBody @Valid RegisterRequestDto registerReqDTO) {
        return userService.createUser(registerReqDTO)
            .map(response -> ResponseEntity.ok(response))
            .onErrorResume(e -> {
                log.error("Error registering user: {}", e.getMessage());
                if (e.getMessage().contains("Username already exists") || 
                    e.getMessage().contains("Email already exists")) {
                    return Mono.error(e); 
                }
                return Mono.error(e); 
            });
    }


    @GetMapping("/check-username")
    public Mono<ResponseEntity<Map<String, Boolean>>> checkUsername(@RequestParam String username) {
        log.info("Checking if username exists: {}", username);
        return userService.checkUsernameExists(username)
            .map(exists -> ResponseEntity.ok(Map.of("exists", exists)));
    }


    @GetMapping("/get-auth-info")
    public Mono<AuthInfoResponseDto> getMethodName(@RequestParam String username) {
        return userService.getAuthInfo(username);
    }
    
}
