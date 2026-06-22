// Вынести преобразование в отдельный mapper-класс

package com.example.demo.utils;

import com.example.demo.model.dto.NotificationDto;
import com.example.demo.model.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {
    
    public NotificationDto toDto(Notification notification) {
        if (notification == null) return null;
        
        return NotificationDto.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .channel(notification.getChannel())
                .status(notification.getStatus())
                .createdAt(notification.getCreatedAt())
                .sentAt(notification.getSentAt())
                .recipientId(notification.getRecipient().getId())
                .build();
    }
}