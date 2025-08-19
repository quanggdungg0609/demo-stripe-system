package com.exemple.demo.application.dto;

import com.exemple.demo.domain.entity.User.AccountStatus;
import com.exemple.demo.domain.entity.User.AccountType;

import lombok.Builder;
import lombok.Data;

/**
 * Data Transfer Object for authentication information response.
 * Contains username, account type and account status.
 */
@Data
@Builder
public class AuthInfoResponseDto {
    private String username;
    private String email;
    private AccountType accountType;
    private AccountStatus accountStatus;
}