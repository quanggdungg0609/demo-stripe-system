package com.exemple.demo.infrastructure.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Transient; // Thêm import này
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * User entity for reactive database mapping using R2DBC.
 * Maps to the 'users' table in PostgreSQL database.
 * This version is improved with Lombok, immutability concepts, and auditing.
 */
@Data 
@Builder
@AllArgsConstructor
@NoArgsConstructor 
@Table("users")
public class UserEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    @Column("username")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column("email")
    private String email;

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name cannot exceed 100 characters")
    @Column("first_name")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100, message = "Last name cannot exceed 100 characters")
    @Column("last_name")
    private String lastName;


    @NotBlank(message = "Organization name is required")
    @Size(max = 200, message = "Organization name cannot exceed 200 characters")
    @Column("organization_name")
    private String organizationName;

    @NotNull(message = "Account type is required")
    @Column("account_type")
    @Builder.Default
    private AccountType accountType = AccountType.CUSTOMER;

    @NotNull(message = "Account status is required")
    @Column("account_status")
    @Builder.Default
    private AccountStatus status = AccountStatus.ACTIVE;
    
    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column("updated_at")
    private LocalDateTime updatedAt;

    /**
     * Enum defining the different types of user accounts.
     * Used to control access levels and permissions.
     */
    public enum AccountType {
        CUSTOMER,
        ADMIN,
        MODERATOR
    }
    
    /**
     * Enum defining the different statuses of user accounts.
     */
    public enum AccountStatus {
        ACTIVE,    // Account is active and usable
        INACTIVE,  // Account is temporarily inactive
        DELETED,   // Account has been deleted
        BANNED     // Account has been banned
    }

    /**
     * Creates a persistence entity from a domain entity.
     * Maps all fields from User domain entity to UserEntity for database operations.
     * 
     * @param user the domain entity to convert
     * @return UserEntity the corresponding persistence entity
     */
    public static UserEntity fromDomainEntity(com.exemple.demo.domain.entity.User user) {
        if (user == null) {
            return null;
        }
        
        UserEntity entity = UserEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                // Đã xóa password
                .organizationName(user.getOrganizationName())
                .accountType(user.getAccountType() != null ? 
                    AccountType.valueOf(user.getAccountType().name()) : 
                    AccountType.CUSTOMER)
                .status(user.getStatus() != null ?
                    AccountStatus.valueOf(user.getStatus().name()) :
                    AccountStatus.ACTIVE)
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
        
        // Đánh dấu entity là mới nếu đang tạo mới (không có createdAt)
        if (user.getCreatedAt() == null) {
            entity.setAsNew();
        }
        
        return entity;
    }

    /**
     * Converts this persistence entity to a domain entity.
     * Maps all fields from UserEntity to User for business logic operations.
     * 
     * @return User the corresponding domain entity
     */
    public com.exemple.demo.domain.entity.User toDomainEntity() {
        return com.exemple.demo.domain.entity.User.builder()
                .id(id)
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .organizationName(organizationName)
                .accountType(accountType != null ? 
                    com.exemple.demo.domain.entity.User.AccountType.valueOf(accountType.name()) : 
                    com.exemple.demo.domain.entity.User.AccountType.CUSTOMER)
                .status(status != null ?
                    com.exemple.demo.domain.entity.User.AccountStatus.valueOf(status.name()) :
                    com.exemple.demo.domain.entity.User.AccountStatus.ACTIVE)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }

    @Override
    public String toString() {
        return "UserEntity{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", organizationName='" + organizationName + '\'' +
                ", accountType=" + accountType +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
    
    @Transient
    private boolean newEntity = false;
    
    /**
     * Determines if this entity is new or already exists in the database.
     * This method is used by Spring Data R2DBC to decide whether to perform an INSERT or UPDATE.
     * 
     * @return true if this entity is new and should be inserted, false if it exists and should be updated
     */
    @Override
    @Transient
    public boolean isNew() {
        return this.newEntity || id == null;
    }
    
    /**
     * Marks this entity as new, forcing an INSERT operation when saved.
     * 
     * @return this entity instance for method chaining
     */
    public UserEntity setAsNew() {
        this.newEntity = true;
        return this;
    }
}