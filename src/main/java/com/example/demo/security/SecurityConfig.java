package com.example.demo.security;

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
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(c -> c
                // Paginas publicas — no requieren login
                .requestMatchers(
                    "/",
                    "/presentation/inicio/show",
                    "/login",
                    "/css/**",
                    "/images/**"
                ).permitAll()
                // Documentos requiere estar autenticado
                .requestMatchers("/presentation/documentos/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(c -> c
                .loginPage("/login")
                .permitAll()
                // Al hacer login exitoso va directo a DOCUMENTOS
                .defaultSuccessUrl("/presentation/documentos/show")
            )
            .logout(c -> c
                .permitAll()
                // Al hacer logout regresa a INICIO
                .logoutSuccessUrl("/presentation/inicio/show")
            )
            .exceptionHandling(c -> c
                .accessDeniedPage("/presentation/inicio/show")
            )
            .csrf(c -> c.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}