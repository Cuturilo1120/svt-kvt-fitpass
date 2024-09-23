package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.ReviewDTO;
import com.fitPass.demo.model.entity.*;
import com.fitPass.demo.repository.ReviewRepository;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.ReviewService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    ReviewRepository reviewRepository;
    @Autowired
    FacilityService facilityService;

    @Override
    public Review create(ReviewDTO reviewDTO) {
        Review review = new Review();
        if(reviewDTO.getComment() != null){
            review.setLeftA(new Comment(reviewDTO.getComment()));
        }
        review.setHidden(reviewDTO.isHidden());
        review.setWithRating(new Rate(reviewDTO.getRate()));
        review.setMadeBy(new User(reviewDTO.getUser()));
        review.setExcerciseCount(reviewDTO.getExerciseCount());
        review.setCreatedAt(LocalDateTime.now());
        Optional<Facility> facility = facilityService.findById(reviewDTO.getFacilityId());
        if(facility.isPresent()){
            review.setBelongsTo(facility.get());
        }
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

}
