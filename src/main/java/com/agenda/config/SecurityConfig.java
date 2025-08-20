package com.agenda.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.frameoptions.XFrameOptionsHeaderWriter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() // desativa CSRF (para testes com Postman, etc.)
                .headers().frameOptions().disable() // necessário para o console H2
                .and()
                .authorizeHttpRequests()
                .requestMatchers("/h2-console/**").permitAll() // permite acesso ao console H2
                .anyRequest().permitAll(); // libera todas as rotas

        return http.build();
    }
}