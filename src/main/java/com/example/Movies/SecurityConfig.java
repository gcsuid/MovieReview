package com.example.Movies;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// @Configuration tells Spring this class defines application beans.
@Configuration
public class SecurityConfig {

	// @Bean means the return value of this method becomes a Spring-managed object in the app context.
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		// This project currently allows every request without authentication.
		// CSRF is disabled, which is common for JSON APIs during early development.
		http
			.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
			.csrf(csrf -> csrf.disable());

		// http.build() finishes the fluent configuration and returns the security filter chain bean.
		return http.build();
	}
}
