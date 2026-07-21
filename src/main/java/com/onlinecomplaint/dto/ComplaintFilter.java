package com.onlinecomplaint.dto;

import com.onlinecomplaint.entity.ComplaintCategory;
import com.onlinecomplaint.entity.ComplaintPriority;
import com.onlinecomplaint.entity.ComplaintStatus;

public record ComplaintFilter(
        ComplaintCategory category,
        ComplaintPriority priority,
        ComplaintStatus status,
        String search
) {
}
