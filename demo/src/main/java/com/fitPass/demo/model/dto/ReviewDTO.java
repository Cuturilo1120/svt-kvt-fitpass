package com.fitPass.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    private long facilityId;
    private String facilityName;
    private int equipmentRating;
    private int staffRating;
    private int hygieneRating;
    private int spaceRating;
    private String comment;
    private Boolean hidden;
}

