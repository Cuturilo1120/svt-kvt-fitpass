package com.fitPass.demo.model.dto;

import com.fitPass.demo.model.entity.DayOfWeek;
import lombok.*;


import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkDayDTO {
    private LocalDate validFrom;
    private DayOfWeek day;
    private LocalTime from;
    private LocalTime until;
}
