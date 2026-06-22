package com.example.demo;

import com.example.demo.model.dto.NotificationDto;
import com.example.demo.model.entity.Notification;
import com.example.demo.model.entity.User;
import com.example.demo.model.enums.NotificationChannel;
import com.example.demo.model.enums.NotificationStatus;
import com.example.demo.repository.NotificationRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.NotificationService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Создание, поиск, ошибки уведомлений

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    private User createTestUser() {
        User user = new User();
        user.setId(1L);
        user.setEmail("ivan@test.com");
        return user;
    }

    private NotificationDto createNotificationDto() {
        return NotificationDto.builder()
                .title("Напоминание")
                .message("Завтра занятие по Spring")
                .channel(NotificationChannel.EMAIL)
                .recipientId(1L)
                .build();
    }

    @Test
    void shouldCreateNotification() {
        // given
        User user = createTestUser();
        NotificationDto dto = createNotificationDto();
        
        Notification savedNotification = new Notification();
        savedNotification.setTitle(dto.getTitle());
        savedNotification.setMessage(dto.getMessage());
        savedNotification.setChannel(dto.getChannel());
        savedNotification.setStatus(NotificationStatus.CREATED);
        savedNotification.setRecipient(user);
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(notificationRepository.save(any(Notification.class))).thenReturn(savedNotification);

        // when
        Notification result = notificationService.createNotification(dto);

        // then
        assertNotNull(result);
        assertEquals("Напоминание", result.getTitle());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(user, result.getRecipient());
        
        verify(userRepository, times(1)).findById(1L);
        verify(notificationRepository, times(1)).save(any(Notification.class));
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // given
        NotificationDto dto = createNotificationDto();
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // when & then
        assertThrows(RuntimeException.class, () -> {
            notificationService.createNotification(dto);
        });
        
        verify(notificationRepository, never()).save(any(Notification.class));
    }

    @Test
    void shouldGetAllNotifications() {
        // given
        Notification notification1 = new Notification();
        Notification notification2 = new Notification();
        List<Notification> notifications = Arrays.asList(notification1, notification2);
        
        when(notificationRepository.findAll()).thenReturn(notifications);

        // when
        List<Notification> result = notificationService.getAllNotifications();

        // then
        assertEquals(2, result.size());
        verify(notificationRepository, times(1)).findAll();
    }

    @Test
    void shouldGetNotificationById() {
        // given
        Notification notification = new Notification();
        notification.setId(1L);
        notification.setTitle("Тест");
        
        when(notificationRepository.findById(1L)).thenReturn(Optional.of(notification));

        // when
        Notification result = notificationService.getNotificationById(1L);

        // then
        assertNotNull(result);
        assertEquals("Тест", result.getTitle());
        verify(notificationRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenNotificationNotFound() {
        // given
        when(notificationRepository.findById(99L)).thenReturn(Optional.empty());

        // when & then
        assertThrows(RuntimeException.class, () -> {
            notificationService.getNotificationById(99L);
        });
    }

    @Test
    void shouldGetNotificationsByStatus() {
        // given
        List<Notification> notifications = Arrays.asList(new Notification(), new Notification());
        when(notificationRepository.findByStatus(NotificationStatus.CREATED))
            .thenReturn(notifications);

        // when
        List<Notification> result = notificationService.getNotificationsByStatus(NotificationStatus.CREATED);

        // then
        assertEquals(2, result.size());
        verify(notificationRepository, times(1)).findByStatus(NotificationStatus.CREATED);
    }
}