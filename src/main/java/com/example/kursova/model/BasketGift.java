package com.example.kursova.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "BASKET_GIFTS")
public class BasketGift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "basket_id")
    private Basket basket;

    @ManyToOne
    @JoinColumn(name = "gift_id")
    private Gift gift;
}
