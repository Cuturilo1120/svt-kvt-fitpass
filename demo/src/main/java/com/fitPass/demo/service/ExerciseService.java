package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.ExerciseDTO;
import com.fitPass.demo.model.entity.Exercise;

public interface ExerciseService {

    Exercise save(ExerciseDTO exerciseDTO);

}
