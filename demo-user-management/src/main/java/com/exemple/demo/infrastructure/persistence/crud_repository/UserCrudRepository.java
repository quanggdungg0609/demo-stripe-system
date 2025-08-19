package com.exemple.demo.infrastructure.persistence.crud_repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.exemple.demo.infrastructure.persistence.entity.UserEntity;

import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Reactive repository interface for User entity operations using R2DBC.
 * Extends ReactiveCrudRepository to provide basic CRUD operations with reactive types.
 */
@Repository
public interface UserCrudRepository extends ReactiveCrudRepository<UserEntity, UUID> {

    /**
     * Finds a user by username.
     * 
     * @param username the username to search for
     * @return Mono<UserEntity> containing the user if found, empty Mono otherwise
     */
    Mono<UserEntity> findByUsername(String username);



    /**
     * Finds a user by email address.
     * 
     * @param email the email address to search for
     * @return Mono<UserEntity> containing the user if found, empty Mono otherwise
     */
    Mono<UserEntity> findByEmail(String email);

    /**
     * Checks if a user exists with the given username.
     * 
     * @param username the username to check
     * @return Mono<Boolean> true if user exists, false otherwise
     */
    Mono<Boolean> existsByUsername(String username);

    /**
     * Checks if a user exists with the given email.
     * 
     * @param email the email to check
     * @return Mono<Boolean> true if user exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);

    /**
     * Finds a user by username or email.
     * 
     * @param username the username to search for
     * @param email the email to search for
     * @return Mono<UserEntity> containing the user if found, empty Mono otherwise
     */
    @Query("SELECT * FROM users WHERE username = :username OR email = :email")
    Mono<UserEntity> findByUsernameOrEmail(String username, String email);

    /**
     * Finds all active users.
     * 
     * @return Flux<UserEntity> containing all active users
     */
    @Query("SELECT * FROM users WHERE is_active = true")
    reactor.core.publisher.Flux<UserEntity> findAllActiveUsers();
}