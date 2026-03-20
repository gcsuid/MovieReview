package com.example.Movies;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication is the main convenience annotation for a Spring Boot app.
// It combines:
// 1. @Configuration -> this class can define beans
// 2. @EnableAutoConfiguration -> Spring Boot configures common defaults automatically
// 3. @ComponentScan -> Spring looks for @Controller, @Service, @Repository, etc.
@SpringBootApplication
public class MoviesApplication {

	// Java starts here. Spring Boot builds the application context,
	// creates beans, and starts the embedded web server.
	public static void main(String[] args) {
		SpringApplication.run(MoviesApplication.class, args);
	}
}
