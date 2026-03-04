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

    // Since we don't have SecurityContextHolder populated by a gateway filter
    // automatically in the service,
    // we can either pass the email via an HTTP header from the API Gateway,
    // or decode the JWT here.
    // In a stateless microservice architecture with API Gateway, the gateway
    // usually passes X-User-Email.
    // For simplicity, we assume the frontend passes the email in a query param or
    // request header,
    // OR we will extract it from the JWT directly if passed.
    // Let's assume API gateway passes 'X-Auth-User-Email' in headers, or we just
    // take it as param.
    // Given the monolith relied on SecurityContext, we'll extract it from the Auth
    // header JWT.

    private String getEmailFromHeader(HttpServletRequest request) {
        // Mock method to represent getting the authenticated user's email.
        // Needs a real JWT decoding if used directly, or Gateway enrichment.
        // For the sake of matching the monolith's flow, we'll pretend gateway passes
        // X-Email.
        String email = request.getHeader("X-Email");
        if (email == null) {
            // fallback for missing header if gateway isn't doing it yet.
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
