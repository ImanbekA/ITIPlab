package com.example.demo.utils;

import com.example.demo.model.dto.UserDto;
import com.example.demo.model.entity.User;
import com.example.demo.model.enums.UserRole;

public class TestDataFactory {
    
    public static UserDto createUserDto() {
        return UserDto.builder()
                .name("Иван Иванов")
                .email("ivan@test.com")
                .phone("+79991234567")
                .deviceToken("device-123")
                .telegramChatId("telegram-456")
                .build();
    }
    
    public static User createUser() {
        User user = new User();
        user.setId(1L);
        user.setName("Иван Иванов");
        user.setEmail("ivan@test.com");
        user.setPhone("+79991234567");
        user.setRole(UserRole.ROLE_USER);
        return user;
    }
}