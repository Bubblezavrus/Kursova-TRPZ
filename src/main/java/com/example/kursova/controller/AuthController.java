package com.example.kursova.controller;
import com.example.kursova.model.AppUser;
import com.example.kursova.model.Basket;
import com.example.kursova.repository.AppUserRepository;
import com.example.kursova.repository.BasketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final BasketRepository basketRepository;
    private final PasswordEncoder passwordEncoder;

    // Сторінка логіну
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Сторінка реєстрації
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Обробка реєстрації
    @PostMapping("/register")
    public String registerUser(@RequestParam String email, @RequestParam String password, Model model) {

        if (appUserRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "User already exists!");
            return "register";
        }

        // Створюємо нового юзера
        AppUser user = new AppUser();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // Обов'язково шифруємо пароль!
        user.setRole("USER");
        appUserRepository.save(user);

        // Створюємо йому кошик
        Basket basket = new Basket();
        basket.setUser(user);
        basketRepository.save(basket);

        return "redirect:/login";
    }
}
