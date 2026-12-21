package com.petpal.petpal.service;

import com.petpal.petpal.entity.*;
import com.petpal.petpal.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopService {

    private final ShopItemRepository shopItemRepository;
    private final InventoryRepository inventoryRepository;
    private final PetRepository petRepository;
    private final PetService petService;

    public List<ShopItem> getItems() {
        return shopItemRepository.findAll();
    }

    public List<Inventory> getInventory(Long petId, Long userId) {
        petService.getPet(petId, userId);
        return inventoryRepository.findByPetId(petId);
    }

    public Pet buyItem(Long petId, Long itemId, Long userId) {

        Pet pet = petService.getPet(petId, userId);

        ShopItem item = shopItemRepository.findById(itemId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Item not found"));

        if (pet.getCoins() < item.getPrice()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Not enough coins");
        }

        Inventory inventory = inventoryRepository
                .findByPetIdAndItemId(petId, itemId)
                .orElseGet(Inventory::new);

        if ("accessory".equals(item.getType())
                && inventory.getQuantity() > 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Already owned");
        }

        inventory.setPet(pet);
        inventory.setItem(item);
        inventory.setQuantity(inventory.getQuantity() + 1);

        pet.setCoins(pet.getCoins() - item.getPrice());

        inventoryRepository.save(inventory);

        return petRepository.save(pet);
    }

    public Pet useItem(Long petId, Long itemId, Long userId) {

        Pet pet = petService.getPet(petId, userId);

        Inventory inventory = inventoryRepository
                .findByPetIdAndItemId(petId, itemId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Item not owned"));

        if (inventory.getQuantity() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Item unavailable");
        }

        ShopItem item = inventory.getItem();

        switch (item.getType()) {

            case "food" -> {
                pet.setHunger(Math.max(0, pet.getHunger() - 30));
                inventory.setQuantity(inventory.getQuantity() - 1);
            }

            case "toy" ->
                pet.setHappiness(Math.min(100, pet.getHappiness() + 20));

            case "accessory" ->
                pet.setAccessory(item.getIcon());

            default -> throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid item");
        }

        inventoryRepository.save(inventory);

        return petRepository.save(pet);
    }
}
