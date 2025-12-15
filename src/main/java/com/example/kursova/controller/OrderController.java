package com.example.kursova.controller;

import com.example.kursova.model.Address;
import com.example.kursova.model.AppUser;
import com.example.kursova.model.Basket;
import com.example.kursova.model.ShopOrder;
import com.example.kursova.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final ShopOrderRepository shopOrderRepository;
    private final AddressRepository addressRepository;
    private final BasketRepository basketRepository;
    private final BasketGiftRepository basketGiftRepository;
    private final AppUserRepository appUserRepository;

    @GetMapping("/order/checkout")
    public String checkoutPage(Principal principal) {
        String email = principal.getName();
        AppUser user = appUserRepository.findByEmail(email).orElseThrow();

        Basket basket = basketRepository.findByUserId(user.getId()).orElseThrow();

        if (basketGiftRepository.findAllByBasketId(basket.getId()).isEmpty()) {
            return "redirect:/basket";
        }
        return "checkout";
    }

    @PostMapping("/order/create")
    @Transactional
    public String createOrder(@RequestParam String userName,
                              @RequestParam String userSurname,
                              @RequestParam String city,
                              @RequestParam Integer deptNum,
                              @RequestParam String phone,
                              Principal principal) {

        // Отримуємо РЕАЛЬНОГО юзера
        String email = principal.getName();
        AppUser user = appUserRepository.findByEmail(email).orElseThrow();

        // Зберігаємо адресу
        Address address = new Address();
        address.setCity(city);
        address.setDepartmentNumber(deptNum);
        addressRepository.save(address);

        // Створюємо замовлення
        ShopOrder order = new ShopOrder();
        order.setUser(user);
        order.setAddress(address);
        order.setUserName(userName);
        order.setUserSurname(userSurname);
        order.setUserPhone(phone);
        order.setUserEmail(user.getEmail());
        order.setStatus("New");

        shopOrderRepository.save(order);

        // Очищаємо кошик цього юзера
        Basket basket = basketRepository.findByUserId(user.getId()).orElseThrow();
        basketGiftRepository.deleteAllByBasketId(basket.getId());

        return "redirect:/orders";
    }

    @GetMapping("/orders")
    public String myOrders(Model model, Principal principal) {
        String email = principal.getName();
        AppUser user = appUserRepository.findByEmail(email).orElseThrow();

        List<ShopOrder> orders = shopOrderRepository.findAllByUserId(user.getId());
        model.addAttribute("orders", orders);
        return "orders";
    }
}