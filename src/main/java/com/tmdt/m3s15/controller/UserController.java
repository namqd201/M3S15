package com.tmdt.m3s15.controller;

import com.tmdt.m3s15.dto.UpdateRoleRequest;
import com.tmdt.m3s15.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/{id}/role")
    public ResponseEntity<?> updateRole(@PathVariable Long id,
                                        @RequestBody UpdateRoleRequest request) {
        return ResponseEntity.ok(userService.updateRole(id, request.getRole()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMe(Authentication authentication) {

        String email = authentication.getName();
        return ResponseEntity.ok(userService.getCurrentUser(email));
    }
}
