package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.ReviewDTO;
import com.fitPass.demo.model.entity.Review;

public interface ReviewService {
    Review create(ReviewDTO reviewDTO);
}
