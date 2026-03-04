package com.optiroute.user.controller;

import com.optiroute.user.dto.UpdateProfileRequest;
import com.optiroute.user.entity.User;
import com.optiroute.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private UserService userService;

    private String getUsernameFromHeader(HttpServletRequest request) {
        String username = request.getHeader("X-Username");
        if (username == null) {
            // fallback
            throw new RuntimeException("Missing X-Username header from API Gateway");
        }
        return username;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getAdminProfile(HttpServletRequest request) {
        try {
            String username = getUsernameFromHeader(request);
            return ResponseEntity.ok(userService.getAdminProfile(username));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching profile: " + e.getMessage());
        }
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateAdminProfile(HttpServletRequest request,
            @RequestBody UpdateProfileRequest profileRequest) {
        try {
            String username = getUsernameFromHeader(request);
            return ResponseEntity.ok(userService.updateAdminProfile(username, profileRequest));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating profile: " + e.getMessage());
        }
    }
}
