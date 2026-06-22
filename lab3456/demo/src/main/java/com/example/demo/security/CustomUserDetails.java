package com.example.demo.security;

import com.example.demo.model.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final User user;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Превращаем роль (например, "ROLE_USER") в объект, понятный Spring
        return List.of(new SimpleGrantedAuthority(user.getRole().name()));
    }

    @Override
    public String getPassword() {
        return user.getPassword(); // зашифрованный пароль
    }

    @Override
    public String getUsername() {
        return user.getEmail(); // email используется как логин
    }

    // Эти методы можно вернуть true (аккаунт не заблокирован, не просрочен и т.д.)
    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }

    // Дополнительный метод, чтобы получить исходного пользователя
    public User getUser() { return user; }
}