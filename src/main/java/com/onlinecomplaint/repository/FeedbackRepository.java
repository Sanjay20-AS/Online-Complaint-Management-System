package com.onlinecomplaint.repository;

import com.onlinecomplaint.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByComplaint_ComplaintId(String complaintId);
}
