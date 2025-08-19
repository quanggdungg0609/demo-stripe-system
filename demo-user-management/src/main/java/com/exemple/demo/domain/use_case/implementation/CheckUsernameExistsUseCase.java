package com.exemple.demo.domain.use_case.implementation;

import org.springframework.stereotype.Component;

import com.exemple.demo.domain.use_case.interfaces.ICheckUsernameExistsUseCase;
import com.exemple.demo.infrastructure.repository.interfaces.IUserRepository;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class CheckUsernameExistsUseCase implements ICheckUsernameExistsUseCase {
    
    private final IUserRepository userRepository;
    
    public CheckUsernameExistsUseCase(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    /**
     * Checks if a username already exists in the database
     * 
     * @param username The username to check
     * @return Mono<Boolean> true if username exists, false otherwise
     */
    @Override
    public Mono<Boolean> execute(String username) {
        log.debug("Checking if username exists: {}", username);
        return userRepository.existsByUsername(username)
                .doOnSuccess(exists -> {
                    if (exists) {
                        log.debug("Username {} already exists", username);
                    } else {
                        log.debug("Username {} does not exist", username);
                    }
                })
                .doOnError(error -> {
                    log.error("Error checking if username exists: {}", username, error);
                });
    }
}