package com.petpal.petpal.config;

import com.petpal.petpal.entity.ShopItem;
import com.petpal.petpal.repository.ShopItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadShopItems(ShopItemRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                repository.saveAll(List.of(
                    new ShopItem(null, "Pet Food", "🍖", "food", 20),
                    new ShopItem(null, "Milk", "🥛", "food", 15),
                    new ShopItem(null, "Ball", "🎾", "toy", 30),
                    new ShopItem(null, "Teddy Bear", "🧸", "toy", 40),
                    new ShopItem(null, "Crown", "👑", "accessory", 100),
                    new ShopItem(null, "Bow", "🎀", "accessory", 50),
                    new ShopItem(null, "Glasses", "🕶️", "accessory", 75),
                    new ShopItem(null, "Hat", "🎩", "accessory", 60)
                ));

                System.out.println("PetPal shop items initialized");
            }
        };
    }
}
