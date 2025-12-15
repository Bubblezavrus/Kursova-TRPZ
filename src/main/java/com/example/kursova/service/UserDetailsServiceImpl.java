package com.example.kursova.service;
import com.example.kursova.model.AppUser;
import com.example.kursova.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Шукаємо користувача в БД по email
        AppUser appUser = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Перетворюємо нашого AppUser у User, який розуміє Spring Security
        return User.builder()
                .username(appUser.getEmail())
                .password(appUser.getPassword()) // Пароль має бути зашифрований
                .roles(appUser.getRole()) //
                .build();
    }
}
