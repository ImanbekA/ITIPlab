package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class NotificationManager {
    
    // Для части 5 - коллекция всех сервисов
    private final List<MessageService> allServices;
    private final Map<String, MessageService> servicesMap;
    
    @Autowired
    public NotificationManager(List<MessageService> messageServices) {
        this.allServices = messageServices;
        
        // Создаем карту сервисов по имени
        this.servicesMap = new HashMap<>();
        for (MessageService service : messageServices) {
            String serviceName = service.getClass().getSimpleName().toLowerCase();
            servicesMap.put(serviceName, service);
        }
    }
    
    // Отправить всем (часть 5)
    public void notifyAll(String message, String recipient) {
        System.out.println("\n=== Отправка всем сервисам ===");
        allServices.forEach(service -> service.sendMessage(message, recipient));
    }
    
    // Отправить конкретным сервисам (дополнительное задание)
    public void notifySpecific(String message, String recipient, String serviceType) {
        String key = serviceType.toLowerCase();
        MessageService service = servicesMap.get(key);
        if (service != null) {
            service.sendMessage(message, recipient);
        } else {
            System.out.println("Сервис '" + serviceType + "' не найден. Доступные: " + servicesMap.keySet());
        }
    }
    
    // Получить все сервисы
    public List<MessageService> getAllServices() {
        return allServices;
    }
}