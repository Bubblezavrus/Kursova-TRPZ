package com.example.kursova.repository;

import com.example.kursova.model.Gift;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GiftRepository extends JpaRepository<Gift, Long> {

    List<Gift> findAllByCategoryId(Long categoryId);
}
