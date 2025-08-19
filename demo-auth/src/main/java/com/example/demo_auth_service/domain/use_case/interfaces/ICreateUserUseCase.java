package com.example.demo_auth_service.domain.use_case.interfaces;

import com.example.demo_auth_service.domain.pojo.UserPojo;

import reactor.core.publisher.Mono;

public interface ICreateUserUseCase {
    Mono<UserPojo> execute(String username, String password);
}
