package com.onlinecomplaint.service;

import com.onlinecomplaint.dto.CommentRequest;
import com.onlinecomplaint.dto.CommentResponse;
import com.onlinecomplaint.dto.ComplaintFilter;
import com.onlinecomplaint.dto.ComplaintRequest;
import com.onlinecomplaint.dto.ComplaintResponse;
import com.onlinecomplaint.dto.ComplaintStatusUpdateRequest;
import com.onlinecomplaint.dto.ComplaintUpdateRequest;
import com.onlinecomplaint.dto.FeedbackRequest;
import com.onlinecomplaint.dto.FeedbackResponse;
import com.onlinecomplaint.entity.Comment;
import com.onlinecomplaint.entity.Complaint;
import com.onlinecomplaint.entity.ComplaintStatus;
import com.onlinecomplaint.entity.Feedback;
import com.onlinecomplaint.entity.Role;
import com.onlinecomplaint.entity.User;
import com.onlinecomplaint.exception.BadRequestException;
import com.onlinecomplaint.exception.ResourceNotFoundException;
import com.onlinecomplaint.repository.CommentRepository;
import com.onlinecomplaint.repository.ComplaintRepository;
import com.onlinecomplaint.repository.FeedbackRepository;
import com.onlinecomplaint.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final CommentRepository commentRepository;
    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;

    public ComplaintService(ComplaintRepository complaintRepository, CommentRepository commentRepository, FeedbackRepository feedbackRepository, UserRepository userRepository) {
        this.complaintRepository = complaintRepository;
        this.commentRepository = commentRepository;
        this.feedbackRepository = feedbackRepository;
        this.userRepository = userRepository;
    }

    public ComplaintResponse createComplaint(ComplaintRequest request, Authentication authentication) {
        User user = currentUser(authentication);
        Complaint complaint = new Complaint();
        complaint.setTitle(request.title());
        complaint.setDescription(request.description());
        complaint.setCategory(request.category());
        complaint.setPriority(request.priority());
        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setCreatedBy(user);
        complaint = complaintRepository.save(complaint);
        return mapComplaint(complaintRepository.save(complaint));
    }

    public ComplaintResponse updateOwnComplaint(String complaintId, ComplaintUpdateRequest request, Authentication authentication) {
        User user = currentUser(authentication);
        Complaint complaint = findComplaint(complaintId);
        if (!complaint.getCreatedBy().getEmail().equalsIgnoreCase(user.getEmail())) {
            throw new BadRequestException("You can only edit your own complaint");
        }
        if (complaint.getStatus() != ComplaintStatus.OPEN) {
            throw new BadRequestException("Complaint can only be edited before assignment");
        }
        complaint.setTitle(request.title());
        complaint.setDescription(request.description());
        complaint.setCategory(request.category());
        complaint.setPriority(request.priority());
        return mapComplaint(complaintRepository.save(complaint));
    }

    public ComplaintResponse addComment(String complaintId, CommentRequest request, Authentication authentication) {
        User user = currentUser(authentication);
        Complaint complaint = findComplaint(complaintId);
        Comment comment = new Comment();
        comment.setMessage(request.message());
        comment.setComplaint(complaint);
        comment.setCommentedBy(user);
        comment = commentRepository.save(comment);
        complaint.getComments().add(comment);
        return mapComplaint(complaintRepository.save(complaint));
    }

    public ComplaintResponse addFeedback(String complaintId, FeedbackRequest request, Authentication authentication) {
        User user = currentUser(authentication);
        Complaint complaint = findComplaint(complaintId);
        if (!complaint.getCreatedBy().getEmail().equalsIgnoreCase(user.getEmail())) {
            throw new BadRequestException("You can only provide feedback for your own complaint");
        }
        if (complaint.getStatus() != ComplaintStatus.RESOLVED && complaint.getStatus() != ComplaintStatus.CLOSED) {
            throw new BadRequestException("Feedback can only be submitted after resolution");
        }
        Feedback existing = feedbackRepository.findByComplaint_ComplaintId(complaintId).orElse(null);
        if (existing == null) {
            existing = new Feedback();
            existing.setComplaint(complaint);
        }
        existing.setRating(request.rating());
        existing.setRemarks(request.remarks());
        feedbackRepository.save(existing);
        complaint.setFeedback(existing);
        return mapComplaint(complaintRepository.save(complaint));
    }

    @Transactional(readOnly = true)
    public Page<ComplaintResponse> viewOwnComplaints(Authentication authentication, int page, int size, String sortBy, String direction) {
        User user = currentUser(authentication);
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));
        return complaintRepository.findByCreatedBy_Email(user.getEmail(), pageable).map(this::mapComplaint);
    }

    @Transactional(readOnly = true)
    public Page<ComplaintResponse> adminListComplaints(ComplaintFilter filter, int page, int size, String sortBy, String direction) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));
        if (filter != null && filter.search() != null && !filter.search().isBlank()) {
            return complaintRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(filter.search(), filter.search(), pageable).map(this::mapComplaint);
        }
        if (filter != null && filter.status() != null) {
            return complaintRepository.findByStatus(filter.status(), pageable).map(this::mapComplaint);
        }
        if (filter != null && filter.priority() != null) {
            return complaintRepository.findByPriority(filter.priority(), pageable).map(this::mapComplaint);
        }
        if (filter != null && filter.category() != null) {
            return complaintRepository.findByCategory(filter.category(), pageable).map(this::mapComplaint);
        }
        return complaintRepository.findAll(pageable).map(this::mapComplaint);
    }

    public ComplaintResponse updateStatus(String complaintId, ComplaintStatusUpdateRequest request, Authentication authentication) {
        User admin = currentUser(authentication);
        if (!admin.getRoles().contains(Role.ADMIN)) {
            throw new BadRequestException("Only admin users can update complaint status");
        }
        Complaint complaint = findComplaint(complaintId);
        complaint.setStatus(request.status());
        complaint.setAssignedAdmin(admin);
        if (request.resolutionNotes() != null && !request.resolutionNotes().isBlank()) {
            complaint.setResolutionNotes(request.resolutionNotes());
        }
        return mapComplaint(complaintRepository.save(complaint));
    }

    public ComplaintResponse assignComplaint(String complaintId, String adminEmail, Authentication authentication) {
        User currentAdmin = currentUser(authentication);
        if (!currentAdmin.getRoles().contains(Role.ADMIN)) {
            throw new BadRequestException("Only admin users can assign complaints");
        }
        Complaint complaint = findComplaint(complaintId);
        User assignedAdmin = userRepository.findByEmail(adminEmail.toLowerCase())
                .orElseThrow(() -> new ResourceNotFoundException("Assigned admin not found"));
        if (!assignedAdmin.getRoles().contains(Role.ADMIN)) {
            throw new BadRequestException("Target user is not an admin");
        }
        complaint.setAssignedAdmin(assignedAdmin);
        complaint.setStatus(ComplaintStatus.ASSIGNED);
        return mapComplaint(complaintRepository.save(complaint));
    }

    public ComplaintResponse closeComplaint(String complaintId, Authentication authentication) {
        User admin = currentUser(authentication);
        if (!admin.getRoles().contains(Role.ADMIN)) {
            throw new BadRequestException("Only admin users can close complaints");
        }
        Complaint complaint = findComplaint(complaintId);
        complaint.setStatus(ComplaintStatus.CLOSED);
        return mapComplaint(complaintRepository.save(complaint));
    }

    @Transactional(readOnly = true)
    public List<ComplaintResponse> recentComplaints() {
        return complaintRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream().limit(10).map(this::mapComplaint).toList();
    }

    private Complaint findComplaint(String complaintId) {
        return complaintRepository.findByComplaintId(complaintId)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found: " + complaintId));
    }

    private User currentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new BadRequestException("Authentication is required");
        }
        return userRepository.findByEmail(authentication.getName().toLowerCase())
                .orElseThrow(() -> new ResourceNotFoundException("Current user not found"));
    }

    private ComplaintResponse mapComplaint(Complaint complaint) {
        return new ComplaintResponse(
                complaint.getComplaintId(),
                complaint.getTitle(),
                complaint.getDescription(),
                complaint.getCategory(),
                complaint.getPriority(),
                complaint.getStatus(),
                complaint.getCreatedAt(),
                complaint.getUpdatedAt(),
                complaint.getAssignedAdmin() != null ? complaint.getAssignedAdmin().getFullName() : null,
                complaint.getResolutionNotes(),
                complaint.getComments().stream().map(this::mapComment).toList(),
                complaint.getFeedback() != null ? mapFeedback(complaint.getFeedback()) : null
        );
    }

    private CommentResponse mapComment(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getMessage(),
                comment.getCommentedBy() != null ? comment.getCommentedBy().getFullName() : null,
                comment.getCreatedAt()
        );
    }

    private FeedbackResponse mapFeedback(Feedback feedback) {
        return new FeedbackResponse(feedback.getRating(), feedback.getRemarks(), feedback.getCreatedAt());
    }
}
