package com.example.demo;

import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VerifyTimesTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldVerifyExactNumberOfCalls() {
        // Пример демонстрации verify с times
        
        // Вызываем метод несколько раз для демонстрации
        // (в реальном тесте здесь был бы вызов тестируемого метода)
        userRepository.findAll();
        userRepository.findAll();

        // Проверяем, что findAll был вызван ровно 2 раза
        verify(userRepository, times(2)).findAll();
        
        // times(0) - не вызывался
        // times(1) - вызван 1 раз
        // atLeast(1) - как минимум 1 раз
        // atMost(2) - не более 2 раз
        // never() - никогда не вызывался (то же что times(0))
    }
}