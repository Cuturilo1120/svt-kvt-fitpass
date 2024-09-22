package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Manages;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ManagesDTO {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long userId;
    private Long facilityId;

    public ManagesDTO(Manages manages){
        this.id = manages.getId();
        this.startDate = manages.getStartDate();
        if(manages.getEndDate() != null){
            this.endDate = manages.getEndDate();
        }
        this.userId = manages.getUser().getId();
        this.facilityId = manages.getFacility().getId();
    }

}
