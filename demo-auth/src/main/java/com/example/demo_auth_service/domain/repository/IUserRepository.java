package com.example.demo_auth_service.domain.repository;

import java.util.UUID;

import com.example.demo_auth_service.domain.pojo.UserPojo;

import reactor.core.publisher.Mono;

public interface IUserRepository {
    Mono<UserPojo> save(UserPojo userPojo);
    Mono<UserPojo> findByUsername(String username);
    Mono<UserPojo> findById(UUID id);
}