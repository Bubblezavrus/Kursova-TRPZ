package com.example.kursova.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "BASKETS")
public class Basket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}
