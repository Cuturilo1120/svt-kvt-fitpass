package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.DayOfWeek;
import com.fitPass.demo.model.entity.WorkDay;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
public class WorkDayDTO {

    private Long id;
    private LocalDate validFrom;
    private DayOfWeek day;
    private LocalTime fromTime;
    private LocalTime untilTime;


    public WorkDayDTO(WorkDay workDay){
        this.id = workDay.getId();
        this.validFrom = workDay.getValidFrom();
        this.day = workDay.getDayOfWeek();
        this.fromTime = workDay.getFrom();
        this.untilTime = workDay.getUntil();
    }

}
