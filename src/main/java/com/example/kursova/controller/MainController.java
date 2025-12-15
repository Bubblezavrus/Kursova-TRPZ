package com.example.kursova.controller;
import com.example.kursova.model.Gift;
import com.example.kursova.repository.CategoryRepository;
import com.example.kursova.repository.GiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final GiftRepository giftRepository;
    private final CategoryRepository categoryRepository;

    @GetMapping("/") // головна сторінка
    public String home(Model model, @RequestParam(name = "categoryId", required = false) Long categoryId) {

        //  список категорій сбоку
        model.addAttribute("categories", categoryRepository.findAll());

        // якщо є обрана категорія то показуємо фільтровані товари, інакше - всі
        if (categoryId != null) {
            model.addAttribute("gifts", giftRepository.findAllByCategoryId(categoryId));
            model.addAttribute("activeCategoryId", categoryId);
        } else {
            model.addAttribute("gifts", giftRepository.findAll());
        }

        return "index";
    }
    // Перегляд одного товару
    @GetMapping("/gift/{id}")
    public String productPage(@PathVariable Long id, Model model) {
        Gift gift = giftRepository.findById(id).orElseThrow(() -> new RuntimeException("Gift not found"));
        model.addAttribute("gift", gift);
        return "product-details";
    }

}
