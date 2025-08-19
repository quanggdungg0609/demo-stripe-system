package com.example.demo_auth_service.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo_auth_service.domain.repository.IRefreshTokenRepository;
import com.example.demo_auth_service.domain.repository.IUserRepository;
import com.example.demo_auth_service.infrastructure.persistence.crud_repository.RefreshTokenRepository;
import com.example.demo_auth_service.infrastructure.persistence.crud_repository.UserRepository;
import com.example.demo_auth_service.infrastructure.repository.RefreshTokenRepositoryImpl;
import com.example.demo_auth_service.infrastructure.repository.UserRepositoryImpl;

@Configuration
public class RepositoryConfig {

    @Bean
    public IRefreshTokenRepository refreshTokenRepositoryAdapter(RefreshTokenRepository crudRepository) {
        return new RefreshTokenRepositoryImpl(crudRepository);
    }
    
    @Bean
    public IUserRepository userRepositoryAdapter(UserRepository crudRepository) {
        return new UserRepositoryImpl(crudRepository);
    }
}