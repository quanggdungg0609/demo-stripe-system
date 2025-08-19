package com.exemple.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;

import io.github.cdimascio.dotenv.Dotenv;

@EnableR2dbcAuditing
@SpringBootApplication
public class DemoStripeUserManagementApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().directory("./").load();  
        dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));
		SpringApplication.run(DemoStripeUserManagementApplication.class, args);
	}

}
