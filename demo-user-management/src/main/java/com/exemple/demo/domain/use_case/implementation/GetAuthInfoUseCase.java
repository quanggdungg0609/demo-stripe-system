package com.exemple.demo.domain.use_case.implementation;

import org.springframework.stereotype.Component;

import com.exemple.demo.application.exception.UserNotFoundException;
import com.exemple.demo.domain.entity.User;
import com.exemple.demo.domain.use_case.interfaces.IGetAuthInfoUseCase;
import com.exemple.demo.infrastructure.persistence.crud_repository.UserCrudRepository;
import com.exemple.demo.infrastructure.persistence.entity.UserEntity;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class GetAuthInfoUseCase implements IGetAuthInfoUseCase {
    
    private final UserCrudRepository userCrudRepository;
    
    public GetAuthInfoUseCase(UserCrudRepository userCrudRepository) {
        this.userCrudRepository = userCrudRepository;
    }
    
    /**
     * Gets authentication information for a user by username
     * 
     * @param username The username to look up
     * @return Mono<User> containing the user if found
     */
    @Override
    public Mono<User> execute(String username) {
        log.debug("Getting auth info for username: {}", username);
        return userCrudRepository.findByUsername(username)
                .switchIfEmpty(Mono.error(new UserNotFoundException("User not found with username: " + username)))
                .map(UserEntity::toDomainEntity)
                .doOnSuccess(user -> log.debug("Found user with username: {}", username))
                .doOnError(error -> log.error("Error finding user with username: {}", username, error));
    }
}