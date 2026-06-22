package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Базовый метод
    @GetMapping("/hello")
    public String sayHello() {
        return "Привет, Spring Boot!";
    }

    // Задание 1: /goodbye
    @GetMapping("/goodbye")
    public String sayGoodbye() {
        return "До свидания, Spring Boot!";
    }

    // Задание 2: параметр name
    @GetMapping("/greet")
    public String greet(@RequestParam(defaultValue = "Гость") String name) {
        return "Привет, " + name + "!";
    }

    // Задание 3 (дополнительное): name и age
    @GetMapping("/userinfo")
    public String userInfo(@RequestParam String name, @RequestParam int age) {
        return "Пользователь: " + name + ", возраст: " + age + " лет.";
    }
}