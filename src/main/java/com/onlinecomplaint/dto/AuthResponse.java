package com.onlinecomplaint.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        String role,
        String fullName,
        String email
) {
}
