package com.laborlink.user;

import java.time.Instant;

public record UserResponse(
    Long id,
    String fullName,
    String email,
    String phoneNumber,
    AccountRole role,
    String location,
    Instant createdAt
) {
    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getId(), user.getFullName(), user.getEmail(),
            user.getPhoneNumber(), user.getRole(), user.getLocation(), user.getCreatedAt());
    }
}