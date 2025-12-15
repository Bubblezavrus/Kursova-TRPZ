package com.example.kursova.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                        // 1. Дозволяємо всім: Головна, Реєстрація, Логін, Картинки/Стилі
                        .requestMatchers("/", "/register", "/login", "/images/**", "/css/**", "/js/**", "/error").permitAll()

                        // 2. Тільки для Адміна
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // 3. Тільки для зареєстрованих (Кошик та Замовлення)
                        .requestMatchers("/basket/**", "/order/**", "/orders").authenticated()

                        // 4. Все інше теж вимагає входу (на всяк випадок)
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login") // Наша власна сторінка логіну
                        .defaultSuccessUrl("/", true) // Куди перенаправити після успішного входу
                        .permitAll()
                )
                .logout((logout) -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                // Вимикаємо CSRF захист для спрощення (у курсових це допустимо)
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}