package com.example.demo_auth_service.domain.pojo;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Builder
@EqualsAndHashCode(callSuper = true)
public class UserAuthInfoPojo extends BasePojo{
    private String username;
    private String email;
    private AccountType accountType;
    private AccountStatus accountStatus;

    public enum AccountType {
        CUSTOMER,
        ADMIN,
        MODERATOR
    }

    public enum AccountStatus {
        ACTIVE,    // Account is active and usable
        INACTIVE,  // Account is temporarily inactive
        DELETED,   // Account has been deleted
        BANNED     // Account has been banned
    }
}
