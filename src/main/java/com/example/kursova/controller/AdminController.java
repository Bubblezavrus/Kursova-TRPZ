package com.example.kursova.controller;
import com.example.kursova.model.Gift;
import com.example.kursova.repository.CategoryRepository;
import com.example.kursova.repository.GiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final GiftRepository giftRepository;
    private final CategoryRepository categoryRepository;
    private final com.example.kursova.repository.ShopOrderRepository shopOrderRepository;

    // 1. Головна сторінка адмінa
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("gifts", giftRepository.findAll());
        return "admin";
    }

    // 2. Форма додавання нового товару
    @GetMapping("/gift/new")
    public String showAddForm(Model model) {
        model.addAttribute("gift", new Gift()); // Порожній об'єкт для форми
        model.addAttribute("categories", categoryRepository.findAll()); // Список категорій для вибору
        return "gift-form";
    }

    // 3. Форма редагування існуючого товару
    @GetMapping("/gift/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Gift gift = giftRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid gift Id:" + id));

        model.addAttribute("gift", gift);
        model.addAttribute("categories", categoryRepository.findAll());
        return "gift-form";
    }

    // 4. Збереження товару
    @PostMapping("/gift/save")
    public String saveGift(@ModelAttribute("gift") Gift gift) {
        giftRepository.save(gift);
        return "redirect:/admin";
    }

    // 5. Видалення товару
    @GetMapping("/gift/delete/{id}")
    public String deleteGift(@PathVariable Long id) {
        giftRepository.deleteById(id);
        return "redirect:/admin";
    }
    // CATEGORIES
    // 1. Показати список категорій
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin-categories";
    }

    // 2. Форма для нової категорії
    @GetMapping("/category/new")
    public String showCategoryForm(Model model) {
        model.addAttribute("category", new com.example.kursova.model.Category());
        return "category-form";
    }

    // 3. Зберегти категорію
    @PostMapping("/category/save")
    public String saveCategory(@ModelAttribute("category") com.example.kursova.model.Category category) {
        categoryRepository.save(category);
        return "redirect:/admin/categories";
    }

    // 4. Видалити категорію
    @GetMapping("/category/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryRepository.deleteById(id);
        return "redirect:/admin/categories";
    }

    // --- ORDERS MANAGEMENT ---

    @GetMapping("/orders")
    public String listAllOrders(Model model) {
        // Отримуємо ВСІ замовлення (сортування по ID, щоб нові були внизу або зверху)
        model.addAttribute("orders", shopOrderRepository.findAll());
        return "admin-orders";
    }
    // Зміна статусу замовлення
    @PostMapping("/order/status")
    public String updateOrderStatus(@RequestParam Long orderId, @RequestParam String status) {
        com.example.kursova.model.ShopOrder order = shopOrderRepository.findById(orderId).orElseThrow();
        order.setStatus(status);
        shopOrderRepository.save(order);
        return "redirect:/admin/orders";
    }
}