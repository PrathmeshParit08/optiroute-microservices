package com.optiroute.user.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String username;
    private String mobileNumber;
    // Excluding password logic from user-service
}
