package com.exemple.demo.infrastructure.repository.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.exemple.demo.domain.entity.User;
import com.exemple.demo.infrastructure.persistence.crud_repository.UserCrudRepository;
import com.exemple.demo.infrastructure.persistence.entity.UserEntity;
import com.exemple.demo.infrastructure.repository.interfaces.IUserRepository;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Repository
public class UserRepository implements IUserRepository {

    private final UserCrudRepository userCrudRepository;

    /**
     * Constructor for UserRepository with dependency injection.
     * 
     * @param userCrudRepository the R2DBC repository for database operations
     */
    public UserRepository(UserCrudRepository userCrudRepository) {
        this.userCrudRepository = userCrudRepository;
    }

    /**
     * Saves a new user to the database using R2DBC reactive operations.
     * Converts domain entity to persistence entity, saves it, and converts back.
     * 
     * @param user the domain user entity to save
     * @return Mono<User> containing the saved user with generated ID and timestamps
     */
    @Override
    public Mono<User> save(User user) {
        try {
            log.debug("Attempting to save user with username: {}", user.getUsername());
            
            // Convert domain entity to persistence entity
            UserEntity userEntity = UserEntity.fromDomainEntity(user);
            
            // Save using R2DBC repository and convert back to domain entity
            return userCrudRepository.save(userEntity)
                    .map(savedEntity -> {
                        log.debug("Successfully saved user with ID: {}", savedEntity.getId());
                        return savedEntity.toDomainEntity();
                    })
                    .doOnError(error -> {
                        log.error("Error saving user with username: {}", user.getUsername(), error);
                    });
                    
        } catch (Exception e) {
            log.error("Unexpected error while saving user: {}", user.getUsername(), e);
            return Mono.error(new RuntimeException("Failed to save user: " + e.getMessage(), e));
        }
    }
    
    /**
     * Kiểm tra xem username đã tồn tại trong hệ thống chưa
     * 
     * @param username username cần kiểm tra
     * @return Mono<Boolean> true nếu username đã tồn tại, false nếu chưa
     */
    @Override
    public Mono<Boolean> existsByUsername(String username) {
        return userCrudRepository.existsByUsername(username);
    }
    
    /**
     * Kiểm tra xem email đã tồn tại trong hệ thống chưa
     * 
     * @param email email cần kiểm tra
     * @return Mono<Boolean> true nếu email đã tồn tại, false nếu chưa
     */
    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return userCrudRepository.existsByEmail(email);
    }
}
