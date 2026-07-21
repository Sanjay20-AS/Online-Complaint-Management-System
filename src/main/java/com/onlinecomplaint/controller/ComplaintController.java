package com.onlinecomplaint.controller;

import com.onlinecomplaint.dto.CommentRequest;
import com.onlinecomplaint.dto.ComplaintFilter;
import com.onlinecomplaint.dto.ComplaintRequest;
import com.onlinecomplaint.dto.ComplaintResponse;
import com.onlinecomplaint.dto.ComplaintStatusUpdateRequest;
import com.onlinecomplaint.dto.ComplaintUpdateRequest;
import com.onlinecomplaint.dto.FeedbackRequest;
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

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping
    public ResponseEntity<ComplaintResponse> create(@Valid @RequestBody ComplaintRequest request, Authentication authentication) {
        return ResponseEntity.ok(complaintService.createComplaint(request, authentication));
    }

    @PutMapping("/{complaintId}")
    public ResponseEntity<ComplaintResponse> updateOwn(@PathVariable String complaintId, @Valid @RequestBody ComplaintUpdateRequest request, Authentication authentication) {
        return ResponseEntity.ok(complaintService.updateOwnComplaint(complaintId, request, authentication));
    }

    @PostMapping("/{complaintId}/comments")
    public ResponseEntity<ComplaintResponse> addComment(@PathVariable String complaintId, @Valid @RequestBody CommentRequest request, Authentication authentication) {
        return ResponseEntity.ok(complaintService.addComment(complaintId, request, authentication));
    }

    @PostMapping("/{complaintId}/feedback")
    public ResponseEntity<ComplaintResponse> addFeedback(@PathVariable String complaintId, @Valid @RequestBody FeedbackRequest request, Authentication authentication) {
        return ResponseEntity.ok(complaintService.addFeedback(complaintId, request, authentication));
    }

    @GetMapping("/me")
    public ResponseEntity<Page<ComplaintResponse>> myComplaints(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        return ResponseEntity.ok(complaintService.viewOwnComplaints(authentication, page, size, sortBy, direction));
    }

    @GetMapping("/recent")
    public ResponseEntity<List<ComplaintResponse>> recent() {
        return ResponseEntity.ok(complaintService.recentComplaints());
    }
}
