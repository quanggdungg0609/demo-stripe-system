package com.example.demo_auth_service.domain.use_case;

import org.springframework.stereotype.Component;

import com.example.demo_auth_service.domain.pojo.UserPojo;
import com.example.demo_auth_service.domain.repository.IUserRepository;
import com.example.demo_auth_service.domain.use_case.interfaces.ICheckUsernameUseCase;

import reactor.core.publisher.Mono;

@Component
public class CheckUsernameUseCase implements ICheckUsernameUseCase{
    private final IUserRepository userRepository;

    public CheckUsernameUseCase(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Mono<UserPojo> execute(String username) {
        return userRepository.findByUsername(username);
    }
}
