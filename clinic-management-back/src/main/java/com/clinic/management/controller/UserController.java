package com.clinic.management.controller;

import com.clinic.management.entity.User;
import com.clinic.management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        User user = userService.register(
                request.get("name"),
                request.get("email"),
                request.get("password")
        );

        if (user == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid data or email already exists"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        User user = userService.login(
                request.get("email"),
                request.get("password")
        );

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Email or password is incorrect"));
        }

        return ResponseEntity.ok(userResponse(user));
    }

    private Map<String, Object> userResponse(User user) {
        return Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail()
        );
    }
}
