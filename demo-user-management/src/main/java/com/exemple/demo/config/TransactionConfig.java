package com.exemple.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

import io.r2dbc.spi.ConnectionFactory;

/**
 * Configuration class for R2DBC transaction management.
 * Provides beans for transaction management in reactive applications.
 */
@Configuration
public class TransactionConfig {

    /**
     * Creates a ReactiveTransactionManager bean for R2DBC.
     * 
     * @param connectionFactory the R2DBC connection factory
     * @return ReactiveTransactionManager for managing R2DBC transactions
     */
    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }
    
    /**
     * Creates a TransactionalOperator bean for programmatic transaction management.
     * 
     * @param transactionManager the reactive transaction manager
     * @return TransactionalOperator for wrapping reactive sequences in transactions
     */
    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }
}