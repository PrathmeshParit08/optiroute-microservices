package com.optiroute.user.controller;

import com.optiroute.user.dto.UpdateProfileRequest;
import com.optiroute.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    private String getEmailFromHeader(HttpServletRequest request) {
        String email = request.getHeader("X-Email");
        if (email == null) {
            throw new RuntimeException("Missing X-Email header from API Gateway");
        }
        return email;
    }

    @PostMapping("/sync")
    public ResponseEntity<?> syncUserProfile(@RequestParam String username, @RequestParam String email,
            @RequestParam String mobileNumber) {
        userService.createProfileIfNotExist(username, email, mobileNumber);
        return ResponseEntity.ok("Profile synced");
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(HttpServletRequest request) {
        try {
            String email = getEmailFromHeader(request);
            return ResponseEntity.ok(userService.getUserProfile(email));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching profile: " + e.getMessage());
        }
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateUserProfile(HttpServletRequest request,
            @RequestBody UpdateProfileRequest profileRequest) {
        try {
            String email = getEmailFromHeader(request);
            return ResponseEntity.ok(userService.updateUserProfile(email, profileRequest));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating profile: " + e.getMessage());
        }
    }

    @DeleteMapping("/profile")
    public ResponseEntity<?> deleteUserProfile(HttpServletRequest request) {
        try {
            String email = getEmailFromHeader(request);
            userService.deleteUserProfile(email);
            return ResponseEntity.ok("Account deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting account: " + e.getMessage());
        }
    }
}
