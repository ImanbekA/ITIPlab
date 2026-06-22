package com.example.demo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Демонстрация основных возможностей JUnit
 */
public class JUnitExamplesTest {

    @BeforeEach
    void setUp() {
        System.out.println("Подготовка перед каждым тестом");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Завершение после каждого теста");
    }

    @BeforeAll
    static void beforeAll() {
        System.out.println("Один раз перед всеми тестами");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("Один раз после всех тестов");
    }

    @Test
    void testAssertions() {
        // Проверка равенства
        assertEquals(5, 2 + 3, "2+3 должно быть 5");
        
        // Проверка на null
        String str = "Hello";
        assertNotNull(str);
        
        // Проверка условия
        assertTrue(str.contains("He"));
        assertFalse(str.isEmpty());
        
        // Проверка на одинаковые объекты
        String a = "test";
        String b = "test";
        assertSame(a, b);
    }
}