package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.ExerciseDTO;
import com.fitPass.demo.model.entity.Exercise;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.security.TokenUtils;
import com.fitPass.demo.service.ExerciseService;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("api/exercises")
public class ExerciseController {

    @Autowired
    TokenUtils tokenUtils;
    @Autowired
    UserService userService;
    @Autowired
    ExerciseService exerciseService;
    @Autowired
    FacilityService facilityService;
    @PostMapping
    public ResponseEntity<ExerciseDTO> create(HttpServletRequest request, @RequestBody ExerciseDTO exerciseDTO){
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        String token = httpServletRequest.getHeader("Authorization");

        if(token == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }

        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = tokenUtils.getEmailFromToken(token);

        User user = userService.findByEmail(email);

        if(user == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }

        if(exerciseDTO == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }

        Optional<Facility> facility = facilityService.findById(exerciseDTO.getFacilityId());
        if(facility.isPresent()){
            if(!(facility.get().isActive())){
                return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
            }
        }

        exerciseDTO.setFromDate(exerciseDTO.getFromDate().plusHours(2));
        exerciseDTO.setUntilDate(exerciseDTO.getUntilDate().plusHours(2));

        exerciseDTO.setUserId(user.getId());
        Exercise exercise = exerciseService.save(exerciseDTO);
        if(exercise == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }
        ExerciseDTO exerciseDTOResp = new ExerciseDTO(exercise);
        return new ResponseEntity<>(exerciseDTOResp, HttpStatus.CREATED);
    }



}
