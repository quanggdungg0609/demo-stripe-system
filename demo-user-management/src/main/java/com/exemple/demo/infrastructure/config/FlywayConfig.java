package com.exemple.demo.infrastructure.config;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Flyway database migrations.
 * This class sets up Flyway to work with the PostgreSQL database.
 */
@Configuration
public class FlywayConfig {

    @Value("${spring.flyway.url}")
    private String url;

    @Value("${spring.flyway.user}")
    private String user;

    @Value("${spring.flyway.password}")
    private String password;

    @Value("${spring.flyway.schemas:public}")
    private String schema;
    
    @Value("${spring.flyway.clean-disabled:false}")
    private boolean cleanDisabled;
    
    @Value("${spring.flyway.clean-on-start:true}")
    private boolean cleanOnStart;

    /**
     * Creates and configures a Flyway instance for database migrations.
     * 
     * @return Configured Flyway instance
     */
    @Bean(initMethod = "migrate")
    public Flyway flyway() {
        Flyway flyway = Flyway.configure()
                .dataSource(url, user, password)
                .schemas(schema)
                .baselineOnMigrate(true)
                .cleanDisabled(cleanDisabled)
                .load();
        
        if (cleanOnStart && !cleanDisabled) {
            flyway.clean();
        }
        
        return flyway;
    }
}