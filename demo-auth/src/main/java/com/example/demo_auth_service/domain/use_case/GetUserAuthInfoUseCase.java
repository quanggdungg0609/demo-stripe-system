package com.example.demo_auth_service.domain.use_case;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;

import com.example.demo_auth_service.domain.pojo.UserAuthInfoPojo;
import com.example.demo_auth_service.domain.use_case.interfaces.IGetUserAuthInfoUseCase;
import com.example.demo_auth_service.infrastructure.http_client.UserManagementHttpClient;

import lombok.extern.log4j.Log4j2;
import reactor.core.publisher.Mono;

@Log4j2
@Component
public class GetUserAuthInfoUseCase implements IGetUserAuthInfoUseCase{
    private final UserManagementHttpClient userManagementHttpClient;
    private final ReactiveRedisTemplate<String, String> reactiveRedisTemplate;

    @Value("${redis.cache-key.user-auth-info}")
    private String userAuthInfoCacheKey;

    public GetUserAuthInfoUseCase(
        UserManagementHttpClient userManagementHttpClient, 
        ReactiveRedisTemplate<String, String> reactiveRedisTemplate
    ) {
        this.userManagementHttpClient = userManagementHttpClient;
        this.reactiveRedisTemplate = reactiveRedisTemplate;
    }

    /**
     * Retrieves authentication information for a user by username
     * 
     * @param username The username to get auth info for
     * @return A Mono containing the user authentication information
     */
    @Override
    public Mono<UserAuthInfoPojo> execute(String username) {
        String key = userAuthInfoCacheKey+"::"+username;
        return reactiveRedisTemplate.opsForValue().get(key)
            .flatMap(json -> {
                UserAuthInfoPojo pojo = UserAuthInfoPojo.fromJson(json, UserAuthInfoPojo.class);
                if (pojo != null) {
                    return Mono.just(pojo);
                }
                return Mono.empty();
            })
            .switchIfEmpty(
                userManagementHttpClient.getUserAuthInfo(username)
                    .doOnSuccess(userAuthInfo -> {
                        String json = userAuthInfo.toJson();
                        reactiveRedisTemplate.opsForValue()
                            .set(key, json, Duration.ofHours(1))
                            .thenReturn(userAuthInfo);
                    })
                    .onErrorResume(error -> {
                        log.error("Failed to get user auth info for user {}: {}", username, error.getMessage());
                        return Mono.empty();
                    })
        );
    }
}
