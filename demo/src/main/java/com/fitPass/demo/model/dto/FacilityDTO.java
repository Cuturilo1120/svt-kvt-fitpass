package com.fitPass.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FacilityDTO {
    private long id;
    private String name;
    private String city;
    private String address;
    private String description;
    private double totalRating;
    private List<String> disciplines;
    private List<WorkDayDTO> workDays;
}
