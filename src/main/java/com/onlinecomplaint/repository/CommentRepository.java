package com.onlinecomplaint.repository;

import com.onlinecomplaint.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByComplaint_ComplaintIdOrderByCreatedAtAsc(String complaintId);
}
