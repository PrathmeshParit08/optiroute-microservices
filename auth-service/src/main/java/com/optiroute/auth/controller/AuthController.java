package com.optiroute.auth.controller;

import com.optiroute.auth.dto.LoginRequest;
import com.optiroute.auth.dto.RegisterRequest;
import com.optiroute.auth.dto.ResetPasswordRequest;
import com.optiroute.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            System.out.println("Login attempt for username: '" + loginRequest.getUsername() + "' with password: '"
                    + loginRequest.getPassword() + "'");
            return ResponseEntity.ok(service.login(loginRequest));
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Authentication failed for username: '" + loginRequest.getUsername() + "'");
            return ResponseEntity.status(401).body("Error: Invalid username or password. Details: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        try {
            return ResponseEntity.ok(service.registerUser(registerRequest));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }

    @GetMapping("/security-question/{email:.+}")
    public ResponseEntity<String> getSecurityQuestion(@PathVariable String email) {
        try {
            return ResponseEntity.ok(service.getSecurityQuestion(email));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request) {
        try {
            return ResponseEntity.ok(service.resetPassword(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/validate")
    public String validateToken(@RequestParam("token") String token) {
        service.validateToken(token);
        return "Token is valid";
    }
}
