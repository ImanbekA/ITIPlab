package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Примеры Junit assertions

public class SimpleTest {

    @Test
    void shouldAddNumbers() {
        int result = 2 + 3;
        assertEquals(5, result);
    }

    @Test
    void shouldCheckString() {
        String value = "Spring Boot";
        assertNotNull(value);
        assertEquals("Spring Boot", value);
        assertTrue(value.startsWith("Spring"));
        assertFalse(value.isEmpty());
    }

    @Test
    void shouldThrowException() {
        assertThrows(ArithmeticException.class, () -> {
            int result = 10 / 0;
        });
    }
}