package com.example.demo.service;

import com.example.demo.model.dto.NotificationDto;
import com.example.demo.model.entity.Notification;
import com.example.demo.model.entity.User;
import com.example.demo.model.enums.NotificationChannel;
import com.example.demo.model.enums.NotificationStatus;
import com.example.demo.repository.NotificationRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService_n {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public Notification createNotification(NotificationDto request) {
        Long recipientId = request.getRecipientId();
        if (recipientId == null) {
            throw new IllegalArgumentException("Recipient ID cannot be null");
        }
        User user = userRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден с id: " + recipientId));

        Notification notification = new Notification();
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setStatus(NotificationStatus.CREATED);
        notification.setRecipient(user);
        
        return notificationRepository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @SuppressWarnings("null")
    public Notification getNotificationById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Уведомление не найдено с id: " + id));
    }

    @Transactional
    public Notification updateNotification(Long id, NotificationDto request) {
        Notification notification = getNotificationById(id);
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        
        // Если статус меняется на SENT, устанавливаем sentAt
        if (request.getStatus() == NotificationStatus.SENT && notification.getStatus() != NotificationStatus.SENT) {
            notification.setSentAt(LocalDateTime.now());
        }
        notification.setStatus(request.getStatus());
        
        return notificationRepository.save(notification);
    }

    @Transactional
    @SuppressWarnings("null")
    public void deleteNotification(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        Notification notification = getNotificationById(id);
        notificationRepository.delete(notification);
    }

    // Дополнительные методы поиска
    public List<Notification> getNotificationsByStatus(NotificationStatus status) {
        return notificationRepository.findByStatus(status);
    }

    public List<Notification> getNotificationsByChannel(NotificationChannel channel) {
        return notificationRepository.findByChannel(channel);
    }

    public List<Notification> getNotificationsByRecipientId(Long recipientId) {
        return notificationRepository.findByRecipientId(recipientId);
    }

    // Часть 6.1
    public List<Notification> getByStatusAndChannel(NotificationStatus status, NotificationChannel channel) {
        return notificationRepository.findByStatusAndChannel(status, channel);
    }

    public List<Notification> getAllNotificationsSortedByDate() {
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }
}