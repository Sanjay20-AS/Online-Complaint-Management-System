package com.onlinecomplaint.dto;

import com.onlinecomplaint.entity.ComplaintStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ComplaintStatusUpdateRequest(
        @NotNull ComplaintStatus status,
        @Size(max = 2000) String resolutionNotes
) {
}
