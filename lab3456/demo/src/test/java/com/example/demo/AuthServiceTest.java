package com.example.demo;

import com.example.demo.model.dto.RegisterRequest;
import com.example.demo.model.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Регистрация, проверка дубликата

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    private RegisterRequest createRegisterRequest() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Иван Иванов");
        request.setEmail("ivan@test.com");
        request.setPassword("qwerty123");
        return request;
    }

    @Test
    void shouldRegisterUser() {
        // given
        RegisterRequest request = createRegisterRequest();
        when(userRepository.findByEmail("ivan@test.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("qwerty123")).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(new User());

        // when
        authService.register(request);

        // then
        verify(userRepository, times(1)).findByEmail("ivan@test.com");
        verify(passwordEncoder, times(1)).encode("qwerty123");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // given
        RegisterRequest request = createRegisterRequest();
        User existingUser = new User();
        when(userRepository.findByEmail("ivan@test.com")).thenReturn(Optional.of(existingUser));

        // when & then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.register(request);
        });
        
        // ИСПРАВЛЕНО: реальное сообщение из AuthService
        assertEquals("Пользователь с email ivan@test.com уже существует", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldRegisterAdmin() {
        // given
        RegisterRequest request = createRegisterRequest();
        when(userRepository.findByEmail("ivan@test.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("qwerty123")).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(new User());

        // when
        authService.registerAdmin(request);

        // then
        verify(userRepository, times(1)).save(any(User.class));
    }
}