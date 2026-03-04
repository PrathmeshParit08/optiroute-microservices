package com.optiroute.user.service;

import com.optiroute.user.dto.UpdateProfileRequest;
import com.optiroute.user.dto.UserProfileDto;
import com.optiroute.user.entity.User;
import com.optiroute.user.entity.Admin;
import com.optiroute.user.repository.UserRepository;
import com.optiroute.user.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdminRepository adminRepository;

    // Optional: Creates profile if doesn't exist (sync from auth-service)
    public void createProfileIfNotExist(String username, String email, String mobileNumber) {
        if (userRepository.findByEmail(email).isEmpty()) {
            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setMobileNumber(mobileNumber);
            userRepository.save(user);
        }
    }

    public UserProfileDto getUserProfile(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            // Because Auth-Service manages creation, User Service might be empty.
            // Ideally we Feign to Auth-Service, but we return a default or error for now.
            throw new RuntimeException("Error: User profile not initialized in user-service!");
        }
        return new UserProfileDto(user.getUsername(), user.getEmail(), user.getMobileNumber());
    }

    public String updateUserProfile(String email, UpdateProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Error: User not found!"));

        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            userRepository.findByUsername(request.getUsername()).ifPresent(u -> {
                if (!u.getEmail().equals(email)) {
                    throw new RuntimeException("Error: Username is already taken!");
                }
            });
            user.setUsername(request.getUsername());
        }

        if (request.getMobileNumber() != null && !request.getMobileNumber().isEmpty()) {
            user.setMobileNumber(request.getMobileNumber());
        }

        userRepository.save(user);
        return "Profile updated successfully!";
    }

    public void deleteUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Error: User not found!"));
        userRepository.delete(user);
    }

    // Admin methods
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

    public UserProfileDto getAdminProfile(String username) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        return new UserProfileDto(admin.getUsername(), admin.getEmail(), admin.getMobileNumber());
    }

    public String updateAdminProfile(String username, UpdateProfileRequest request) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            admin.setUsername(request.getUsername());
        }
        if (request.getMobileNumber() != null && !request.getMobileNumber().isEmpty()) {
            admin.setMobileNumber(request.getMobileNumber());
        }
        adminRepository.save(admin);
        return "Admin Profile updated successfully";
    }
}
