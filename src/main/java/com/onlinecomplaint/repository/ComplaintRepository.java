package com.onlinecomplaint.repository;

import com.onlinecomplaint.entity.Complaint;
import com.onlinecomplaint.entity.ComplaintCategory;
import com.onlinecomplaint.entity.ComplaintPriority;
import com.onlinecomplaint.entity.ComplaintStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    Optional<Complaint> findByComplaintId(String complaintId);

    Page<Complaint> findByCreatedBy_Email(String email, Pageable pageable);

    Page<Complaint> findByCategory(ComplaintCategory category, Pageable pageable);

    Page<Complaint> findByPriority(ComplaintPriority priority, Pageable pageable);

    Page<Complaint> findByStatus(ComplaintStatus status, Pageable pageable);

    Page<Complaint> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description, Pageable pageable);
}
