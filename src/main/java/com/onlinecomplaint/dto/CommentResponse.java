package com.onlinecomplaint.dto;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        String message,
        String commentedBy,
        LocalDateTime createdAt
) {
}
