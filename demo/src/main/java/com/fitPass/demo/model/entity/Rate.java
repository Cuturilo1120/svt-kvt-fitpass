package com.fitPass.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.dto.RateDTO;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ratings")
public class Rate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer equipment;

    @Column(nullable = false)
    private Integer staff;

    @Column(nullable = false)
    private Integer hygene;

    @Column(nullable = false)
    private Integer space;

    public Rate(RateDTO rateDTO) {
        this.id = rateDTO.getId();
        this.equipment = rateDTO.getEquipment();
        this.staff = rateDTO.getStaff();
        this.hygene = rateDTO.getHygene();
        this.space = rateDTO.getSpace();
    }

}
