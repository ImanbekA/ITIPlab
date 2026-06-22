package com.example.demo.config;

import com.example.demo.service.EmailService;
import com.example.demo.service.NotificationManager;
import com.example.demo.service.SmsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AppConfig {
        
    @Bean(name = "configEmailService")
    public EmailService configEmailService() {
        return new EmailService();
    }
    
    @Bean(name = "configSmsService")
    public SmsService configSmsService() {
        return new SmsService();
    }
    
    @Bean(name = "configNotificationManager")
    public NotificationManager configNotificationManager() {
        return new NotificationManager(List.of(configEmailService()));
    }
}