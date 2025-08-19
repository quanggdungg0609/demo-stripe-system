package com.exemple.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration class for WebClient beans
 * Provides configured WebClient instances for various services
 */
@Configuration
public class WebClientConfig {

    @Value("${auth-service.url}")
    private String authServiceUrl;

    /**
     * Creates a WebClient bean for authentication service
     * 
     * @return WebClient configured with auth service base URL
     */
    @Bean
    public WebClient authWebClient() {
        return WebClient.builder()
                .baseUrl(authServiceUrl)
                .build();
    }
}