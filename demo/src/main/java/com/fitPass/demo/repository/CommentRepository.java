package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
