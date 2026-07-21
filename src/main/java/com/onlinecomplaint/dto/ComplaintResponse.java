package com.onlinecomplaint.dto;

import com.onlinecomplaint.entity.ComplaintCategory;
import com.onlinecomplaint.entity.ComplaintPriority;
import com.onlinecomplaint.entity.ComplaintStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ComplaintResponse(
        String complaintId,
        String title,
        String description,
        ComplaintCategory category,
        ComplaintPriority priority,
        ComplaintStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String assignedAdmin,
        String resolutionNotes,
        List<CommentResponse> comments,
        FeedbackResponse feedback
) {
}
