package com.onlinecomplaint.dto;

import com.onlinecomplaint.entity.ComplaintCategory;
import com.onlinecomplaint.entity.ComplaintPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ComplaintUpdateRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank String description,
        @NotNull ComplaintCategory category,
        @NotNull ComplaintPriority priority
) {
}
