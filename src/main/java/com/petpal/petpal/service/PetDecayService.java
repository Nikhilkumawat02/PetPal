package com.petpal.petpal.service;

import com.petpal.petpal.entity.Pet;
import com.petpal.petpal.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PetDecayService {

    private final PetRepository petRepository;

    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void updatePetStats() {

        long now = System.currentTimeMillis();

        for (Pet pet : petRepository.findAll()) {

            long minutes = (now - pet.getLastUpdate()) / 60000;

            if (minutes < 1) continue;

            int elapsed = (int) Math.min(minutes, 1440);

            pet.setHunger(Math.min(100,
                pet.getHunger() + elapsed * 2));

            pet.setHappiness(Math.max(0,
                pet.getHappiness() - elapsed));

            long energyLoss = now / 300000
                - pet.getLastUpdate() / 300000;

            pet.setEnergy(Math.max(0,
                pet.getEnergy() - (int) Math.min(energyLoss, 100)));

            if (pet.getHunger() >= 90) {
                pet.setHealth(Math.max(0,
                    pet.getHealth() - elapsed));
            }

            pet.setLastUpdate(
                pet.getLastUpdate() + minutes * 60000
            );

            petRepository.save(pet);
        }
    }
}
