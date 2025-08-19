package com.example.demo_auth_service.infrastructure.http_client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo_auth_service.domain.pojo.UserAuthInfoPojo;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class UserManagementHttpClient {
    private final WebClient userManagementWebClient;
    

    @Value("${user-management-service.endpoints.check-username-exists}")
    private String checkUsernameExistsEndpoint;

    @Value("${user-management-service.endpoints.get-user-auth-info}")
    private String getUserAuthInfoEndpoint;

    public UserManagementHttpClient(WebClient userManagementWebClient) {
        this.userManagementWebClient = userManagementWebClient;
    }

    /**
     * Checks if a username already exists in the user management service
     * 
     * @param username The username to check
     * @return A Mono containing a boolean indicating whether the username exists
     */
    public Mono<Boolean> checkUsernameExists(String username) {
        log.debug("Checking if username exists: {}", username);
        
        return userManagementWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(checkUsernameExistsEndpoint)
                        .queryParam("username", username)
                        .build())
                .retrieve()
                .bodyToMono(UsernameExistsResponse.class)
                .map(UsernameExistsResponse::isExists)
                .doOnError(error -> log.error("Error checking if username exists: {}", error.getMessage()));
    }
    

    public Mono<UserAuthInfoPojo> getUserAuthInfo(String username) {
        return userManagementWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(getUserAuthInfoEndpoint)
                        .queryParam("username", username)
                        .build())
                .retrieve()
                .bodyToMono(UserAuthInfoPojo.class)
                .doOnError(error -> log.error("Error getting user auth info: {}", error.getMessage()));
    }
    
    /**
     * Response class for the username exists check
     */
    private static class UsernameExistsResponse {
        private boolean exists;
        
        public boolean isExists() {
            return exists;
        }
        
        public void setExists(boolean exists) {
            this.exists = exists;
        }
    }
}
