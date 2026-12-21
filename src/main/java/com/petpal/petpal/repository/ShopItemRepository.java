package com.petpal.petpal.repository;

import com.petpal.petpal.entity.ShopItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopItemRepository
        extends JpaRepository<ShopItem, Long> {
}
