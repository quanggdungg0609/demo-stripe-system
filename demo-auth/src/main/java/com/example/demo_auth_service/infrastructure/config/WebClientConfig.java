package com.example.demo_auth_service.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class WebClientConfig {
    @Value("${user-management-service.url}")
    private String userManagementServiceUrl;

    @Bean
    public WebClient userManagementWebClient(){
        return WebClient.builder()
                .baseUrl(userManagementServiceUrl)
                .build();
    }
}
