package com.tmdt.m3s15.service;

import com.tmdt.m3s15.model.User;
import com.tmdt.m3s15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User updateRole(Long id, String role) {

        List<String> allowedRoles = List.of("ROLE_STAFF", "ROLE_CUSTOMER");

        if (!allowedRoles.contains(role)) {
            throw new RuntimeException("Invalid role");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRole(role);
        return userRepository.save(user);
    }

    public User getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
