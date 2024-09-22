package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
