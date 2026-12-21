package com.petpal.petpal.controller;

import com.petpal.petpal.entity.Pet;
import com.petpal.petpal.dto.PetResponse;
import com.petpal.petpal.service.PetService;
import com.petpal.petpal.repository.PetRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import java.util.Map;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
@Transactional
public class PetProfileController {

    private final PetService petService;
    private final PetRepository petRepository;

    private Long userId(HttpSession session) {

        Long id = (Long) session.getAttribute("userId");

        if (id == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Please login");
        }

        return id;
    }

    @PostMapping("/{id}/rename")
    public PetResponse rename(
            @PathVariable Long id,
            @RequestBody Map<String, String> request,
            HttpSession session) {

        Pet pet = petService.getPet(id, userId(session));

        String name = request.get("name");

        if (name == null || name.isBlank()
                || name.trim().length() > 25) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid name");
        }

        pet.setName(name.trim());

        return PetResponse.from(petRepository.save(pet));
    }

    @PostMapping("/{id}/remove-accessory")
    public PetResponse removeAccessory(
            @PathVariable Long id,
            HttpSession session) {

        Pet pet = petService.getPet(id, userId(session));

        pet.setAccessory(null);

        return PetResponse.from(petRepository.save(pet));
    }
}
