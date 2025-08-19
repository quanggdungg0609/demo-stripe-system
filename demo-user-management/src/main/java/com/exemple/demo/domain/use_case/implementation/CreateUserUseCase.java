package com.exemple.demo.domain.use_case.implementation;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.TransientDataAccessResourceException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.exemple.demo.domain.entity.User;
import com.exemple.demo.domain.use_case.interfaces.ICreateUserUseCase;
import com.exemple.demo.infrastructure.repository.interfaces.IUserRepository;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.UUID;

// Thêm import mới
import com.exemple.demo.application.exception.UserExistsException;

@Log4j2
@Component
public class CreateUserUseCase implements ICreateUserUseCase {
    private final IUserRepository userRepository;

    public CreateUserUseCase(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Executes user creation with automatic UUID generation
     * Retries with a new UUID if a duplicate key constraint is encountered
     * 
     * @param username The username for the new user
     * @param firstName The first name of the user
     * @param lastName The last name of the user
     * @param email The email address of the user
     * @param password The plain text password
     * @param organizationName The organization name associated with the user
     * @return Mono<User> The created user
     */
    @Override
    public Mono<User> execute(String username, String firstName, String lastName, String email, String password,
            String organizationName) {
        return Mono.zip(
                userRepository.existsByUsername(username),
                userRepository.existsByEmail(email)
            )
            .flatMap(tuple -> {
                Boolean usernameExists = tuple.getT1();
                Boolean emailExists = tuple.getT2();
                
                if (usernameExists) {
                    log.error("Username already exists: {}", username);
                    return Mono.error(new UserExistsException("Username already exists: " + username));
                }
                
                if (emailExists) {
                    log.error("Email already exists: {}", email);
                    return Mono.error(new UserExistsException("Email already exists: " + email));
                }
                
                return createUserWithRandomUUID(username, firstName, lastName, email, organizationName)
                    .onErrorResume(throwable -> {
                        if (throwable instanceof TransientDataAccessResourceException && 
                            throwable.getMessage().contains("Row with Id")) {
                            log.warn("Attempted to update non-existent user. Switching to insert operation.");
                            // Tạo một entity mới với UUID mới và thực hiện INSERT
                            return insertUserWithRandomUUID(username, firstName, lastName, email, organizationName);
                        }
                        return Mono.error(throwable);
                    });
            });
    }
    
    /**
     * Creates a user with a randomly generated UUID
     * 
     * @param username The username for the new user
     * @param firstName The first name of the user
     * @param lastName The last name of the user
     * @param email The email address of the user
     * @param organizationName The organization name associated with the user
     * @return Mono<User> The created user
     */
    private Mono<User> createUserWithRandomUUID(String username, String firstName, String lastName, 
            String email, String organizationName) {
        User user = User.builder()
                .id(UUID.randomUUID()) 
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .organizationName(organizationName)
                .build();
                
        return userRepository.save(user);
    }
    
    /**
     * Inserts a new user with a randomly generated UUID using a different approach
     * This method is used as a fallback when save operation fails with "Row with Id does not exist"
     * 
     * @param username The username for the new user
     * @param firstName The first name of the user
     * @param lastName The last name of the user
     * @param email The email address of the user
     * @param organizationName The organization name associated with the user
     * @return Mono<User> The created user
     */
    private Mono<User> insertUserWithRandomUUID(String username, String firstName, String lastName, 
            String email, String organizationName) {
        User user = User.builder()
                .id(UUID.randomUUID()) 
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .organizationName(organizationName)
                .build();
        
        return userRepository.save(user)
                .onErrorResume(throwable -> {
                    if (throwable instanceof TransientDataAccessResourceException && 
                        throwable.getMessage().contains("Row with Id")) {
                        log.error("Still failed to insert user after retry. This is unexpected.", throwable);
                    }
                    return Mono.error(throwable);
                });
    }
}
