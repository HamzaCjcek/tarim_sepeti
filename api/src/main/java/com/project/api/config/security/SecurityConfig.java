package com.project.api.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/email/resend",
                                "/api/users/google",
                                "/api/login",
                                "/api/users/reset-password-request",
                                "/api/users/reset-password",
                                "/api/users/register",
                                "/api/verify").permitAll()
                        .anyRequest().authenticated()
                )
                // CSRF ayarı: public POST endpoint'leri muaf
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(
                                "/api/email/resend",
                                "/api/users/google",
                                "/api/login",
                                "/api/users/reset-password-request",
                                "/api/users/reset-password",
                                "/api/users/register",
                                "/api/verify"
                        )
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

