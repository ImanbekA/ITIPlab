package com.example.demo;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class SpyExampleTest {

    @Test
    void testSpyWithRealList() {
        // Создаём spy для реального списка
        List<String> realList = new ArrayList<>();
        List<String> spyList = spy(realList);
        
        // Используем реальное поведение
        spyList.add("Spring");
        spyList.add("Boot");
        
        assertEquals(2, spyList.size());
        assertEquals("Spring", spyList.get(0));
        
        // Проверяем, что add был вызван 2 раза
        verify(spyList, times(2)).add(anyString());
        
        // Можно переопределить поведение
        when(spyList.size()).thenReturn(100);
        assertEquals(100, spyList.size()); // теперь возвращает 100, а не 2
    }

    @Test
    void testSpyWithOrderVerification() {
        List<String> spyList = spy(new ArrayList<>());
        
        spyList.add("First");
        spyList.add("Second");
        spyList.clear();
        
        // Проверяем порядок вызовов
        InOrder inOrder = inOrder(spyList);
        inOrder.verify(spyList).add("First");
        inOrder.verify(spyList).add("Second");
        inOrder.verify(spyList).clear();
    }
}