package com.example.demo_auth_service.infrastructure.persistence.entity;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("refresh_tokens")
public class RefreshToken {
    @Id
    private UUID id;
    
    @Column("token_hash")
    private String tokenHash;
    
    @Column("user_uuid")
    private UUID userUuid;
    
    @Column("user_agent")
    private String userAgent;
}