package com.optiroute.auth.service;

import com.optiroute.auth.dto.JwtResponse;
import com.optiroute.auth.dto.LoginRequest;
import com.optiroute.auth.dto.RegisterRequest;
import com.optiroute.auth.dto.ResetPasswordRequest;
import com.optiroute.auth.entity.UserCredential;
import com.optiroute.auth.repository.UserCredentialRepository;
import com.optiroute.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserCredentialRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String inputUsername = loginRequest.getUsername();
        UserCredential user = repository.findByUsername(inputUsername).orElse(null);
        if (user == null) {
            user = repository.findByEmail(inputUsername).orElse(null);
        }

        String actualUsername = user != null ? user.getUsername() : inputUsername;
        String jwt = jwtUtil.generateToken(actualUsername);

        String role = "ROLE_USER";
        if (user != null) {
            role = user.getRole();
        }

        return new JwtResponse(jwt, role);
    }

    public String registerUser(RegisterRequest registerRequest) {
        if (repository.existsByUsername(registerRequest.getUsername())) {
            throw new RuntimeException("Error: Username is already taken!");
        }
        if (repository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Error: Email is already in use!");
        }

        UserCredential user = new UserCredential();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setEmail(registerRequest.getEmail());
        user.setMobileNumber(registerRequest.getMobileNumber());
        user.setSecurityQuestion(registerRequest.getSecurityQuestion());
        user.setSecurityAnswer(registerRequest.getSecurityAnswer());
        user.setRole("ROLE_USER");

        repository.save(user);
        return "User registered successfully!";
    }

    public String getSecurityQuestion(String email) {
        UserCredential user = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Error: Email not found!"));
        return user.getSecurityQuestion();
    }

    public String resetPassword(ResetPasswordRequest request) {
        UserCredential user = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Error: Email not found!"));
        if (!user.getSecurityAnswer().equalsIgnoreCase(request.getSecurityAnswer())) {
            throw new RuntimeException("Error: Incorrect security answer!");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        repository.save(user);
        return "Password reset successfully!";
    }

    public void validateToken(String token) {
        jwtUtil.validateToken(token);
    }
}
