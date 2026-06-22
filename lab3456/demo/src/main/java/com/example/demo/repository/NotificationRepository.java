package com.example.demo.repository;

import com.example.demo.model.entity.Notification;
import com.example.demo.model.enums.NotificationChannel;
import com.example.demo.model.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    // Производные методы запроса
    List<Notification> findByStatus(NotificationStatus status);
    List<Notification> findByChannel(NotificationChannel channel);
    List<Notification> findByRecipientId(Long recipientId);
    
    // Часть 6.1: запрос по двум параметрам
    List<Notification> findByStatusAndChannel(NotificationStatus status, NotificationChannel channel);
    
    // Часть 6.2: с сортировкой
    List<Notification> findByStatusOrderByCreatedAtAsc(NotificationStatus status);
    
    // Часть 6.3: JPQL запрос
    @Query("SELECT n FROM Notification n WHERE n.status = :status AND n.channel = :channel")
    List<Notification> findByStatusAndChannelCustom(@Param("status") NotificationStatus status, @Param("channel") NotificationChannel channel);
    
    // Native SQL запрос
    @Query(value = "SELECT * FROM notifications WHERE status = :status AND channel = :channel", nativeQuery = true)
    List<Notification> findNativeByStatusAndChannel(@Param("status") String status, @Param("channel") String channel);

    // Сортировка по дате в порядке убывания
    List<Notification> findAllByOrderByCreatedAtDesc();

    // @Query для поиска по recipientId и статусу
    @Query("SELECT n FROM Notification n WHERE n.recipient.id = :recipientId AND n.status = :status")
    List<Notification> findByRecipientIdAndStatus(@Param("recipientId") Long recipientId, @Param("status") NotificationStatus status);
}