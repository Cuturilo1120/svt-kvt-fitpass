package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Review;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ReviewDTO {

    private Long id;
    private LocalDateTime createdAt;
    private boolean isHidden;
    private Integer exerciseCount;
    private boolean active;
    private UserDTO user;
    private CommentDTO comment;
    private RateDTO rate;
    private Long facilityId;

    public ReviewDTO(Review review){
        this.id = review.getId();
        this.isHidden = review.isHidden();
        this.active = review.isHidden();
        this.createdAt = review.getCreatedAt();
        this.exerciseCount = review.getExcerciseCount();
        this.user = new UserDTO(review.getMadeBy());
        if(review.getLeftA() != null){
            this.comment = new CommentDTO(review.getLeftA());
        }
        this.rate = new RateDTO(review.getWithRating());
        this.facilityId = review.getBelongsTo().getId();
    }

}
