package com.example.kursova.controller;
import com.example.kursova.model.AppUser;
import com.example.kursova.model.Basket;
import com.example.kursova.model.BasketGift;
import com.example.kursova.model.Gift;
import com.example.kursova.repository.AppUserRepository;
import com.example.kursova.repository.BasketGiftRepository;
import com.example.kursova.repository.BasketRepository;
import com.example.kursova.repository.GiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BasketController {

    private final BasketRepository basketRepository;
    private final BasketGiftRepository basketGiftRepository;
    private final GiftRepository giftRepository;
    private final AppUserRepository appUserRepository; // Додали репозиторій юзерів

    // Допоміжний метод: Знайти або створити кошик для поточного юзера
    private Basket getOrCreateBasket(Principal principal) {
        String email = principal.getName(); // Отримуємо email залогіненого юзера
        AppUser user = appUserRepository.findByEmail(email).orElseThrow();

        return basketRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Basket newBasket = new Basket();
                    newBasket.setUser(user);
                    return basketRepository.save(newBasket);
                });
    }

    @GetMapping("/basket")
    public String viewBasket(Model model, Principal principal) {
        if (principal == null) return "redirect:/login"; // На всяк випадок

        Basket basket = getOrCreateBasket(principal);
        List<BasketGift> basketItems = basketGiftRepository.findAllByBasketId(basket.getId());

        BigDecimal totalPrice = basketItems.stream()
                .map(item -> item.getGift().getPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("basketItems", basketItems);
        model.addAttribute("totalPrice", totalPrice);

        return "basket";
    }

    @PostMapping("/basket/add")
    public String addToBasket(@RequestParam Long giftId, Principal principal) {
        Basket basket = getOrCreateBasket(principal);
        Gift gift = giftRepository.findById(giftId).orElseThrow();

        BasketGift basketGift = new BasketGift();
        basketGift.setBasket(basket);
        basketGift.setGift(gift);
        basketGiftRepository.save(basketGift);

        return "redirect:/";
    }

    @GetMapping("/basket/delete/{id}")
    public String deleteFromBasket(@PathVariable Long id) {
        basketGiftRepository.deleteById(id);
        return "redirect:/basket";
    }
}
