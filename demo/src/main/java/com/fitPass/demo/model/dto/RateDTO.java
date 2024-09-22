package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Rate;

@Getter
@Setter
@NoArgsConstructor
public class RateDTO {

    private Long id;
    private Integer equipment;
    private Integer staff;
    private Integer hygene;
    private Integer space;

    public RateDTO(Rate rate){
        this.id = rate.getId();
        this.equipment = rate.getEquipment();
        this.staff = rate.getStaff();
        this.hygene = rate.getHygene();
        this.space = rate.getSpace();
    }

}
