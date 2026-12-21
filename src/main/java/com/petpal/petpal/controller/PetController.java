package com.petpal.petpal.controller;

import com.petpal.petpal.service.PetService;
import com.petpal.petpal.dto.PetResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    private Long userId(HttpSession session) {

        Long id = (Long) session.getAttribute("userId");

        if (id == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Please login");
        }

        return id;
    }

    @PostMapping("/adopt")
    public PetResponse adopt(
            @RequestBody Map<String, String> request,
            HttpSession session) {

        return PetResponse.from(
            petService.adopt(
                userId(session),
                request.get("name"),
                request.get("type")
            )
        );
    }

    @GetMapping("/my")
    public List<PetResponse> getMyPets(HttpSession session) {

        return petService.getMyPets(userId(session))
                .stream()
                .map(PetResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public PetResponse getPet(@PathVariable Long id,
                              HttpSession session) {

        return PetResponse.from(
            petService.getPet(id, userId(session))
        );
    }

    @PostMapping("/{id}/{action}")
    public PetResponse action(@PathVariable Long id,
                              @PathVariable String action,
                              HttpSession session) {

        return PetResponse.from(
            petService.performAction(
                id, userId(session), action
            )
        );
    }
}
