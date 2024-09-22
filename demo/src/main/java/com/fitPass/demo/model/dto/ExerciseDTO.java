package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Exercise;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ExerciseDTO {

    private LocalDateTime fromDate;
    private LocalDateTime untilDate;
    private Long facilityId;
    private Long userId;

    public ExerciseDTO(Exercise exercise){
        this.fromDate = exercise.getFrom();
        this.untilDate = exercise.getUntil();
        this.facilityId = exercise.getAtFacility().getId();
        this.userId = exercise.getWentBy().getId();
    }

}
