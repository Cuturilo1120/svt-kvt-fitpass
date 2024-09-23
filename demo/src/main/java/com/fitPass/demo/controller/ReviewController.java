package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.ReviewDTO;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.Rate;
import com.fitPass.demo.model.entity.Review;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.RateService;
import com.fitPass.demo.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    ReviewService reviewService;
    @Autowired
    RateService rateService;
    @Autowired
    FacilityService facilityService;

    @PostMapping
    ResponseEntity<ReviewDTO> create(@RequestBody @Validated ReviewDTO reviewDTO){
        Review review = reviewService.create(reviewDTO);
        if(review == null){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        ReviewDTO reviewDTO1 = new ReviewDTO(review);

        List<Rate> rateList = rateService.findAll();
        List<Review> reviewList = reviewService.findAll();

        Double rating = 0.0;
        int index = 0;

        for(Rate r: rateList){
            for(Review rev : reviewList) {
                if (Objects.equals(rev.getBelongsTo().getId(), review.getBelongsTo().getId()) &&
                        Objects.equals(rev.getWithRating().getId(), r.getId())) {
                    index++;
                    rating += (r.getEquipment() + r.getHygene() + r.getStaff() + r.getStaff()) / 4.0;
                }
            }
        }

        Optional<Facility> facility = facilityService.findById(review.getBelongsTo().getId());
        double roundedRating = Math.round((rating / index) * 100.0) / 100.0;
        facility.get().setTotalRating(roundedRating);
        facilityService.save(facility.get());

        return new ResponseEntity<>(reviewDTO1,HttpStatus.OK);
    }

}
