package com.petpal.petpal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private String icon;
    private String accessory;

    private int hunger = 20;
    private int happiness = 80;
    private int energy = 100;
    private int health = 100;
    private int coins = 250;
    private int level = 1;
    private int xp = 0;

    private long lastUpdate = System.currentTimeMillis();

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
