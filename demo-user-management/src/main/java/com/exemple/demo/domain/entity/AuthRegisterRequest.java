package com.exemple.demo.domain.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthRegisterRequest {
    private String userUuid;
    private String role;
    private String username;
    private String password;
    private String email;
}
