package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.ReviewDTO;
import com.fitPass.demo.model.entity.Review;
import com.fitPass.demo.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    ReviewService reviewService;

    @PostMapping
    ResponseEntity<ReviewDTO> create(@RequestBody @Validated ReviewDTO reviewDTO){
        Review review = reviewService.create(reviewDTO);
        if(review == null){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        ReviewDTO reviewDTO1 = new ReviewDTO(review);
        return new ResponseEntity<>(reviewDTO1,HttpStatus.OK);
    }

}
