package com.example.demo_auth_service.infrastructure.repository;

import java.util.UUID;


import com.example.demo_auth_service.domain.pojo.UserPojo;
import com.example.demo_auth_service.domain.repository.IUserRepository;
import com.example.demo_auth_service.infrastructure.persistence.crud_repository.UserRepository;
import com.example.demo_auth_service.infrastructure.persistence.entity.User;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserRepositoryImpl implements IUserRepository {

    private final UserRepository userRepository;
    
    @Override
    public Mono<UserPojo> save(UserPojo userPojo) {
        User entity = User.builder()
                .username(userPojo.getUsername())
                .passwordHash(userPojo.getPasswordHash())
                .build();
        
        return userRepository.save(entity)
                .map(savedEntity -> UserPojo.builder()
                        .id(savedEntity.getId())
                        .username(savedEntity.getUsername())
                        .passwordHash(savedEntity.getPasswordHash())
                        .build());
    }

    @Override
    public Mono<UserPojo> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(entity -> UserPojo.builder()
                        .id(entity.getId())
                        .username(entity.getUsername())
                        .passwordHash(entity.getPasswordHash())
                        .build());
    }

    @Override
    public Mono<UserPojo> findById(UUID id) {
        return userRepository.findById(id)
                .map(entity -> UserPojo.builder()
                        .id(entity.getId())
                        .username(entity.getUsername())
                        .passwordHash(entity.getPasswordHash())
                        .build());
    }
}