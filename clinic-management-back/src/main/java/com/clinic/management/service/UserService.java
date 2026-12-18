package com.clinic.management.service;

import com.clinic.management.entity.User;
import com.clinic.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(String name, String email, String password) {
        if (name == null || name.isBlank() ||
                email == null || email.isBlank() ||
                password == null || password.isBlank()) {
            return null;
        }

        String cleanEmail = email.trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(cleanEmail)) {
            return null;
        }

        User user = new User();
        user.setName(name.trim());
        user.setEmail(cleanEmail);
        user.setPassword(password);

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User login(String email, String password) {
        if (email == null || password == null) {
            return null;
        }

        User user = userRepository
                .findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .orElse(null);

        if (user == null || !user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }
}
