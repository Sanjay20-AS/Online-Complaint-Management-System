package com.onlinecomplaint.controller;

import com.onlinecomplaint.dto.ComplaintFilter;
import com.onlinecomplaint.dto.ComplaintResponse;
import com.onlinecomplaint.dto.ComplaintStatusUpdateRequest;
import com.onlinecomplaint.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ComplaintService complaintService;

    public AdminController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/complaints")
    public ResponseEntity<Page<ComplaintResponse>> all(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        ComplaintFilter filter = new ComplaintFilter(
                category != null && !category.isBlank() ? com.onlinecomplaint.entity.ComplaintCategory.valueOf(category.toUpperCase()) : null,
                priority != null && !priority.isBlank() ? com.onlinecomplaint.entity.ComplaintPriority.valueOf(priority.toUpperCase()) : null,
                status != null && !status.isBlank() ? com.onlinecomplaint.entity.ComplaintStatus.valueOf(status.toUpperCase()) : null,
                search
        );
        return ResponseEntity.ok(complaintService.adminListComplaints(filter, page, size, sortBy, direction));
    }

    @PutMapping("/complaints/{complaintId}/status")
    public ResponseEntity<ComplaintResponse> updateStatus(@PathVariable String complaintId, @Valid @RequestBody ComplaintStatusUpdateRequest request, Authentication authentication) {
        return ResponseEntity.ok(complaintService.updateStatus(complaintId, request, authentication));
    }

    @PostMapping("/complaints/{complaintId}/assign")
    public ResponseEntity<ComplaintResponse> assign(@PathVariable String complaintId, @RequestParam String adminEmail, Authentication authentication) {
        return ResponseEntity.ok(complaintService.assignComplaint(complaintId, adminEmail, authentication));
    }

    @PostMapping("/complaints/{complaintId}/close")
    public ResponseEntity<ComplaintResponse> close(@PathVariable String complaintId, Authentication authentication) {
        return ResponseEntity.ok(complaintService.closeComplaint(complaintId, authentication));
    }
}
