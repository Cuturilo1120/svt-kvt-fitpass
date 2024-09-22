package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Discipline;

@Getter
@Setter
@NoArgsConstructor
public class DisciplineDTO {

    private Long id;
    private String name;

    public DisciplineDTO(Discipline discipline) {
        this.id = discipline.getId();
        this.name = discipline.getName();
    }


}
