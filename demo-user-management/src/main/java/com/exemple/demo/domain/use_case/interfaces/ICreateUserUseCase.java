package com.exemple.demo.domain.use_case.interfaces;

import com.exemple.demo.domain.entity.User;

import reactor.core.publisher.Mono;

public interface ICreateUserUseCase {
    
     /**
     * Executes user creation with password hashing
     * @param username The username for the new user
     * @param firstName The first name of the user
     * @param lastName The last name of the user
     * @param email The email address of the user
     * @param password The plain text password to be hashed
     * @param organizationName The organization name associated with the user
     * @return Mono<User> The created user with hashed password
     */
    Mono<User> execute(
        String username,
        String firstName,
        String lastName,
        String email,
        String password,
        String organizationName
    );
}
