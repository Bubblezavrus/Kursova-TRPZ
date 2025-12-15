package com.example.kursova.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ADDRESSES")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    @Column(name = "department_number")
    private Integer departmentNumber;
}
