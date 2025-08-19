package com.exemple.demo.domain.use_case.interfaces;

import com.exemple.demo.domain.entity.User;

import reactor.core.publisher.Mono;

public interface IGetAuthInfoUseCase {
    
    /**
     * Gets authentication information for a user by username
     * 
     * @param username The username to look up
     * @return Mono<User> containing the user if found
     */
    Mono<User> execute(String username);
}