package com.example.okta_sso_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/public", "/auth0logout").permitAll() // allow logout endpoint
                        .anyRequest().authenticated()
                )
                .oauth2Login(Customizer.withDefaults())   
                .logout(logout -> logout
                        .logoutSuccessUrl("/")  // local logout redirects to home
                        .permitAll()
                );

        return http.build();
    }
}