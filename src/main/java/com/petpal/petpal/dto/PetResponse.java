package com.petpal.petpal.dto;

import com.petpal.petpal.entity.Pet;

public record PetResponse(
    Long id,
    String name,
    String type,
    String icon,
    String accessory,
    int hunger,
    int happiness,
    int energy,
    int health,
    int coins,
    int level,
    int xp
) {

    public static PetResponse from(Pet pet) {
        return new PetResponse(
            pet.getId(),
            pet.getName(),
            pet.getType(),
            pet.getIcon(),
            pet.getAccessory(),
            pet.getHunger(),
            pet.getHappiness(),
            pet.getEnergy(),
            pet.getHealth(),
            pet.getCoins(),
            pet.getLevel(),
            pet.getXp()
        );
    }
}
