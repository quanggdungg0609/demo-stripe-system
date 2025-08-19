package com.example.demo_auth_service.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

import io.r2dbc.spi.ConnectionFactory;

/**
 * Configuration class for reactive transaction management
 * Provides beans for transaction management in a reactive environment
 */
@Configuration
public class TransactionConfig {

    /**
     * Creates a reactive transaction manager using the R2DBC connection factory
     * 
     * @param connectionFactory The R2DBC connection factory
     * @return A reactive transaction manager
     */
    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }
    
    /**
     * Creates a transactional operator using the reactive transaction manager
     * This operator can be used for programmatic transaction management in reactive code
     * 
     * @param transactionManager The reactive transaction manager
     * @return A transactional operator
     */
    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }
}