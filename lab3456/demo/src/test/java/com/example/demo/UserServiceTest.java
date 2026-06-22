package com.example.demo;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import com.example.demo.utils.TestDataFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// CRUD операции с пользователем

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUser() {
        // given (подготовка данных)
        UserDto dto = TestDataFactory.createUserDto();
        
        User savedUser = TestDataFactory.createUser();
        
        // когда вызывается save, возвращаем savedUser
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // when (выполнение действия)
        User result = userService.createUser(dto);

        // then (проверка результата)
        assertNotNull(result);
        assertEquals("Иван Иванов", result.getName());
        assertEquals("ivan@test.com", result.getEmail());
        
        // Проверяем, что save был вызван ровно 1 раз
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void shouldGetAllUsers() {
        // given
        List<User> users = Arrays.asList(
            TestDataFactory.createUser(),
            TestDataFactory.createUser()
        );
        when(userRepository.findAll()).thenReturn(users);

        // when
        List<User> result = userService.getAllUsers();

        // then
        assertEquals(2, result.size());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void shouldGetUserById() {
        // given
        User user = TestDataFactory.createUser();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        // when
        User result = userService.getUserById(1L);

        // then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("ivan@test.com", result.getEmail());
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // given
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // when & then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.getUserById(99L);
        });
        
        assertEquals("Пользователь не найден с id: 99", exception.getMessage());
        verify(userRepository, times(1)).findById(99L);
    }

    @Test
    void shouldUpdateUser() {
        // given
        User existingUser = TestDataFactory.createUser();
        UserDto updateDto = UserDto.builder()
                .name("Петр Петров")
                .email("petr@test.com")
                .build();
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(existingUser));
        
        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("Петр Петров");
        updatedUser.setEmail("petr@test.com");
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        // when
        User result = userService.updateUser(1L, updateDto);

        // then
        assertEquals("Петр Петров", result.getName());
        assertEquals("petr@test.com", result.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void shouldDeleteUser() {
        // given
        User user = TestDataFactory.createUser();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        doNothing().when(userRepository).delete(any(User.class));

        // when
        userService.deleteUser(1L);

        // then
        verify(userRepository, times(1)).delete(user);
    }
}