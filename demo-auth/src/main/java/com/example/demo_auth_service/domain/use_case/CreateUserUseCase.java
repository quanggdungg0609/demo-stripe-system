package com.example.demo_auth_service.domain.use_case;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.example.demo_auth_service.domain.pojo.UserPojo;
import com.example.demo_auth_service.domain.repository.IUserRepository;
import com.example.demo_auth_service.domain.use_case.interfaces.ICreateUserUseCase;
import com.example.demo_auth_service.infrastructure.util.PasswordUtil;

import reactor.core.publisher.Mono;

@Component
public class CreateUserUseCase implements ICreateUserUseCase{

    private final IUserRepository userRepository;
    private final PasswordUtil passwordUtil;
    
    public CreateUserUseCase(@Qualifier("userRepositoryAdapter") IUserRepository userRepository, PasswordUtil passwordUtil) {
        this.userRepository = userRepository;
        this.passwordUtil = passwordUtil;
    }
    
    /**
     * Execute the create user use case
     * 
     * @param username The username of the user
     * @param password The plain text password of the user
     * @return A Mono containing the saved user
     */
    public Mono<UserPojo> execute(String username, String password) {
        // Hash the password
        String passwordHash = passwordUtil.hashPassword(password);
        
        // Create the user POJO
        UserPojo userPojo = UserPojo.builder()
                .username(username)
                .passwordHash(passwordHash)
                .build();
        
        // Save the user to the database
        return userRepository.save(userPojo);
    }
}