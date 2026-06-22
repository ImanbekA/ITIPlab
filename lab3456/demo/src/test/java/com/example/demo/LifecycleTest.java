package com.example.demo;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LifecycleTest {

    private List<String> list;

    @BeforeEach
    void setUp() {
        list = new ArrayList<>();
        System.out.println("setUp() - выполняется перед каждым тестом");
    }

    @AfterEach
    void tearDown() {
        list.clear();
        System.out.println("tearDown() - выполняется после каждого теста");
    }

    @BeforeAll
    static void init() {
        System.out.println("init() - один раз перед всеми тестами");
    }

    @AfterAll
    static void destroy() {
        System.out.println("destroy() - один раз после всех тестов");
    }

    @Test
    void testAdd() {
        list.add("Spring");
        assertEquals(1, list.size());
        System.out.println("testAdd()");
    }

    @Test
    void testAddMultiple() {
        list.add("JUnit");
        list.add("Mockito");
        assertEquals(2, list.size());
        System.out.println("testAddMultiple()");
    }
}