package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.RateDTO;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.Rate;
import com.fitPass.demo.model.entity.Review;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.RateService;
import com.fitPass.demo.service.ReviewService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@RestController
@RequestMapping("api/rates")
public class RateController {

    @Autowired
    RateService rateService;
    @Autowired
    FacilityService facilityService;
    @Autowired
    ReviewService reviewService;
    @GetMapping("/{id}")
    ResponseEntity<Rate> getOne(@PathVariable Long id){
        Optional<Rate> rate = rateService.findById(id);
        if(!rate.isPresent()){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        Rate rateResponse = rate.get();
        return new ResponseEntity<>(rateResponse,HttpStatus.OK);
    }
    @PostMapping
    ResponseEntity<RateDTO> create(@RequestBody @Validated RateDTO rateDTO){
        Rate rate = rateService.create(rateDTO);
        if(rate == null){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
        RateDTO rateDTO1 = new RateDTO(rate);

        return new ResponseEntity<>(rateDTO1,HttpStatus.OK);
    }

}
