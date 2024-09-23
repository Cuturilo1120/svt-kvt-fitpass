package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.ReviewDTO;
import com.fitPass.demo.model.entity.Review;

import java.util.List;

public interface ReviewService {
    Review create(ReviewDTO reviewDTO);

    List<Review> findAll();
}
