package com.example.kursova.repository;

import com.example.kursova.model.BasketGift;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BasketGiftRepository extends JpaRepository<BasketGift, Long> {
    List<BasketGift> findAllByBasketId(Long basketId);

    // Видалити всі товари з конкретного кошика (після замовлення)
    void deleteAllByBasketId(Long basketId);
}
