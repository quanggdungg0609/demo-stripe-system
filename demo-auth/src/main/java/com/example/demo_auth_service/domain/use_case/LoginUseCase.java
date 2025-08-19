package com.example.demo_auth_service.domain.use_case;

import org.springframework.stereotype.Component;

import com.example.demo_auth_service.application.dto.TokensDto;
import com.example.demo_auth_service.domain.use_case.interfaces.ILoginUseCase;

import reactor.core.publisher.Mono;

@Component
public class LoginUseCase implements ILoginUseCase {



    @Override
    public Mono<TokensDto> execute(String username, String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
    
}
