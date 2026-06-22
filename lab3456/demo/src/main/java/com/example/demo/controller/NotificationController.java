package com.example.demo.controller;

import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final ApplicationContext context;
    private final NotificationManager notificationManager;
    
    @Autowired
    public NotificationController(ApplicationContext context, NotificationManager notificationManager) {
        this.context = context;
        this.notificationManager = notificationManager;
    }
    
    // ЧАСТЬ 2: Жесткая связь
    @GetMapping("/notify-part2")
    public String notifyPart2(@RequestParam String message, @RequestParam String email) {
        // Жесткая связь - создаем объект вручную
        NotificationManager hardManager = new NotificationManager(
            java.util.List.of(new EmailService())
        );
        hardManager.notifyAll(message, email);
        return "ЧАСТЬ 2: Уведомление отправлено (жесткая связь, создание объекта вручную)";
    }
    
    // ЧАСТЬ 3: Java Config
    @GetMapping("/notify-part3")
    public String notifyPart3(@RequestParam String message, @RequestParam String email) {
        // Получаем бин из конфигурации (создан через @Bean)
        NotificationManager configManager = (NotificationManager) context.getBean("configNotificationManager");
        configManager.notifyAll(message, email);
        return "ЧАСТЬ 3: Уведомление отправлено через Java Config (@Bean)";
    }
    
    // Демонстрация смены сервиса в Java Config
    @GetMapping("/notify-part3-sms")
    public String notifyPart3Sms(@RequestParam String message, @RequestParam String email) {
        // Получаем бин из конфигурации, но используем SMS сервис
        NotificationManager smsManager = new NotificationManager(
            java.util.List.of(context.getBean("configSmsService", SmsService.class))
        );
        smsManager.notifyAll(message, email);
        return "ЧАСТЬ 3: Уведомление отправлено через Java Config (SMS)";
    }
    
    // ЧАСТЬ 4: Аннотации (@Service)
    @GetMapping("/notify-part4")
    public String notifyPart4(@RequestParam String message, @RequestParam String email) {
        // Используем автоматически внедренный NotificationManager
        notificationManager.notifyAll(message, email);
        return "ЧАСТЬ 4: Уведомление отправлено (аннотации @Service)";
    }
    
    // ЧАСТЬ 5: Разрешение конфликтов
    
    // Способ 1: @Primary - используем основной бин (EmailService)
    @GetMapping("/notify-part5-primary")
    public String notifyPart5Primary(@RequestParam String message, @RequestParam String email) {
        notificationManager.notifySpecific(message, email, "emailservice");
        return "ЧАСТЬ 5: @Primary - уведомление через основной сервис (EmailService)";
    }
    
    // Способ 2: @Qualifier - явное указание (демонстрация через выбор)
    @GetMapping("/notify-part5-qualifier")
    public String notifyPart5Qualifier(@RequestParam String message, @RequestParam String email, @RequestParam(defaultValue = "smsservice") String service) {
        notificationManager.notifySpecific(message, email, service);
        return "ЧАСТЬ 5: @Qualifier - уведомление через " + service;
    }
    
    // Способ 3: Коллекция всех сервисов
    @GetMapping("/notify-part5-all")
    public String notifyPart5All(@RequestParam String message, @RequestParam String email) {
        notificationManager.notifyAll(message, email);
        return "ЧАСТЬ 5: Коллекция - уведомление отправлено всеми сервисами";
    }
    
    // Дополнительное задание: список всех сервисов
    @GetMapping("/services")
    public String listServices() {
        StringBuilder sb = new StringBuilder("Доступные сервисы уведомлений:<br/>");
        for (MessageService service : notificationManager.getAllServices()) {
            sb.append("- ").append(service.getClass().getSimpleName()).append("<br/>");
        }
        return sb.toString();
    }
    
    // Дополнительное задание: отправка через конкретный сервис
    @GetMapping("/notify-specific")
    public String notifySpecific(@RequestParam String message, @RequestParam String email, @RequestParam String service) {
        notificationManager.notifySpecific(message, email, service);
        return "Уведомление отправлено через сервис: " + service;
    }
}