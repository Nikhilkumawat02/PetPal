package com.petpal.petpal.controller;

import com.petpal.petpal.service.ShopService;
import com.petpal.petpal.entity.ShopItem;
import com.petpal.petpal.dto.PetResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class ShopController {

    private final ShopService shopService;

    public record InventoryResponse(
        ShopItem item, int quantity
    ) {}

    private Long userId(HttpSession session) {

        Long id = (Long) session.getAttribute("userId");

        if (id == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Please login");
        }

        return id;
    }

    @GetMapping("/items")
    public List<ShopItem> getItems() {
        return shopService.getItems();
    }

    @GetMapping("/inventory/{petId}")
    public List<InventoryResponse> inventory(
            @PathVariable Long petId,
            HttpSession session) {

        return shopService.getInventory(petId, userId(session))
                .stream()
                .map(i -> new InventoryResponse(
                    i.getItem(), i.getQuantity()))
                .toList();
    }

    @PostMapping("/buy/{petId}/{itemId}")
    public PetResponse buy(
            @PathVariable Long petId,
            @PathVariable Long itemId,
            HttpSession session) {

        return PetResponse.from(
            shopService.buyItem(petId, itemId, userId(session))
        );
    }

    @PostMapping("/use/{petId}/{itemId}")
    public PetResponse use(
            @PathVariable Long petId,
            @PathVariable Long itemId,
            HttpSession session) {

        return PetResponse.from(
            shopService.useItem(petId, itemId, userId(session))
        );
    }
}
