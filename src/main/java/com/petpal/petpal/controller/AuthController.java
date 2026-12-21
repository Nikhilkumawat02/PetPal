package com.petpal.petpal.controller;

import com.petpal.petpal.entity.User;
import com.petpal.petpal.service.AuthService;
import com.petpal.petpal.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    @PostMapping("/register")
    public Map<String, Object> register(
            @RequestBody Map<String, String> request) {

        User user = authService.register(
            request.get("name"),
            request.get("email"),
            request.get("password")
        );

        return Map.of(
            "message", "Registration successful",
            "name", user.getName(),
            "email", user.getEmail()
        );
    }

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestBody Map<String, String> request,
            HttpServletRequest servletRequest) {

        User user = authService.login(
            request.get("email"),
            request.get("password")
        );

        HttpSession oldSession = servletRequest.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = servletRequest.getSession(true);
        session.setAttribute("userId", user.getId());

        return Map.of(
            "message", "Login successful",
            "name", user.getName(),
            "email", user.getEmail()
        );
    }

    @GetMapping("/me")
    public Map<String, Object> me(HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Please login");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "User not found"));

        return Map.of(
            "id", user.getId(),
            "name", user.getName(),
            "email", user.getEmail()
        );
    }

    @PostMapping("/logout")
    public Map<String, String> logout(HttpSession session) {

        session.invalidate();

        return Map.of("message", "Logout successful");
    }
}
