package com.onlinecomplaint.dto;

import java.time.LocalDateTime;

public record FeedbackResponse(
        Integer rating,
        String remarks,
        LocalDateTime createdAt
) {
}
