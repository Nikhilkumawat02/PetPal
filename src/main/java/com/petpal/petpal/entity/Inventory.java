package com.petpal.petpal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventory",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"pet_id", "item_id"}
    ))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private ShopItem item;

    private int quantity;
}
