package com.example.demo.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.enums.UserRole;

// JPA - сущность. Отображается на таблицу в БД
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;  // Будет использоваться как логин

    @Column(nullable = false)
    private String password;  // Храним в зашифрованном виде

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;  // ROLE_USER или ROLE_ADMIN

    @Column(nullable = false)
    private String name;

    private String phone;

    private String deviceToken;

    private String telegramChatId;

    private LocalDateTime createdAt;

    @PrePersist             // метод выполняется перед сохранением объекта в БД
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @OneToMany(mappedBy = "recipient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notification> notifications = new ArrayList<>();
}