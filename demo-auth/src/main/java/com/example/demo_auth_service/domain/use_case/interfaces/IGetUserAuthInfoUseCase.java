package com.example.demo_auth_service.domain.use_case.interfaces;

import com.example.demo_auth_service.domain.pojo.UserAuthInfoPojo;

import reactor.core.publisher.Mono;

public interface IGetUserAuthInfoUseCase {
    Mono<UserAuthInfoPojo> execute(String username);
}
