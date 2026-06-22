package com.example.demo.controller;

import com.example.demo.model.dto.RegisterRequest;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return "Пользователь успешно зарегистрирован!";
    }

    // регистрация администратора
    @PostMapping("/register-admin")
    public String registerAdmin(@Valid @RequestBody RegisterRequest request) {
        authService.registerAdmin(request);
        return "Администратор успешно зарегистрирован!";
    }
}