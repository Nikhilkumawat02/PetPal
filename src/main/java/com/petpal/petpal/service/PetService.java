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
public class PetService {

    private final PetRepository petRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;

    public Pet adopt(Long userId, String name, String type) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"));

        if (name == null || name.isBlank() || name.length() > 25) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid pet name");
        }

        if (type == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Select a pet type");
        }

        Pet pet = new Pet();

        pet.setName(name.trim());
        pet.setType(type);
        pet.setUser(user);

        pet.setIcon(switch (type) {
            case "Cat" -> "🐱";
            case "Dog" -> "🐶";
            case "Rabbit" -> "🐰";
            default -> throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid pet type");
        });

        return petRepository.save(pet);
    }

    public List<Pet> getMyPets(Long userId) {
        return petRepository.findByUserId(userId);
    }

    public Pet getPet(Long petId, Long userId) {

        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Pet not found"));

        if (!pet.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "Access denied");
        }

        return pet;
    }

    public Pet performAction(Long petId, Long userId,
                             String action) {

        Pet pet = getPet(petId, userId);

        switch (action) {

            case "feed" -> {
                if (pet.getCoins() < 10 || pet.getHunger() == 0) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Cannot feed pet");
                }

                pet.setCoins(pet.getCoins() - 10);
                pet.setHunger(Math.max(0, pet.getHunger() - 20));
                addXP(pet, 10);
            }

            case "play" -> {
                if (pet.getEnergy() < 15) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Pet needs rest");
                }

                pet.setHappiness(Math.min(100, pet.getHappiness() + 15));
                pet.setEnergy(pet.getEnergy() - 15);
                pet.setHunger(Math.min(100, pet.getHunger() + 10));
                pet.setCoins(pet.getCoins() + 5);
                addXP(pet, 15);
            }

            case "sleep" ->
                pet.setEnergy(Math.min(100, pet.getEnergy() + 25));

            case "clean" -> {
                pet.setHealth(Math.min(100, pet.getHealth() + 10));
                pet.setHappiness(Math.min(100, pet.getHappiness() + 5));
            }

            default -> throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid action");
        }

        Activity activity = new Activity();
        activity.setPet(pet);
        activity.setAction(action);

        activityRepository.save(activity);

        return petRepository.save(pet);
    }

    private void addXP(Pet pet, int amount) {

        pet.setXp(pet.getXp() + amount);

        while (pet.getXp() >= 100) {
            pet.setLevel(pet.getLevel() + 1);
            pet.setXp(pet.getXp() - 100);
            pet.setCoins(pet.getCoins() + 50);
        }
    }
}
