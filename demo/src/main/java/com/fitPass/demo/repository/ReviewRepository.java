package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
