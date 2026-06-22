package com.example.demo.config;

import com.example.demo.security.JwtAuthenticationFilter;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// КОНФИГУРАЦИЯ БЕЗОПАСНОСТИ

@Configuration
@EnableMethodSecurity  // Включает аннотации типа @PreAuthorize
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // Шифрование паролей (BCrypt — надёжный алгоритм)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Менеджер аутентификации (используется в контроллере логина)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // настройка доступа к URL
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Отключаем CSRF (для REST API через Postman проще)
            .csrf(csrf -> csrf.disable())
            
            // НАСТРОЙКА ДОСТУПА К URL
            .authorizeHttpRequests(auth -> auth
                // /auth/** — доступно всем (регистрация, логин)
                .requestMatchers("/auth/**").permitAll()
                // /admin/** — только администраторам
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // /users/** и /notifications/** — аутентифицированным пользователям (USER или ADMIN)
                .requestMatchers("/users/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/notifications/**").hasAnyRole("USER", "ADMIN")
                // Всё остальное — тоже требует аутентификации
                .anyRequest().authenticated()
            )
            
            // Управление сессиями (пока используем сессии, для JWT позже)
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Отключаем форму логина (используем HTTP Basic)
            .formLogin(form -> form.disable())
            
            // Включаем HTTP Basic аутентификацию
            .httpBasic(httpBasic -> {});

            http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}