package com.exemple.demo.domain.use_case.interfaces;

import reactor.core.publisher.Mono;

public interface ICheckUsernameExistsUseCase {
    
    /**
     * Checks if a username already exists in the database
     * 
     * @param username The username to check
     * @return Mono<Boolean> true if username exists, false otherwise
     */
    Mono<Boolean> execute(String username);
}