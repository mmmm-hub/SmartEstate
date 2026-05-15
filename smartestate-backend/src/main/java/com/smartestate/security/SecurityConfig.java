package com.smartestate.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Keep AI and test endpoints open for local development/testing.
                .requestMatchers("/api/ai/**").permitAll()
                .requestMatchers("/api/test/**").permitAll()
                // Existing project behavior: currently allow all routes.
                .anyRequest().permitAll()
            );

        return http.build();
    }
}
