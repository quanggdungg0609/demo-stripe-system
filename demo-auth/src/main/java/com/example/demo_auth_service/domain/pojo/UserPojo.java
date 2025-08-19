package com.example.demo_auth_service.domain.pojo;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Builder
@EqualsAndHashCode(callSuper=true)
public class UserPojo extends BasePojo {
    private UUID id;
    private String username;
    private String passwordHash;
}