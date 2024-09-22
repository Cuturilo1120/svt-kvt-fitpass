package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.ExerciseDTO;
import com.fitPass.demo.model.entity.Exercise;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.model.entity.WorkDay;
import com.fitPass.demo.repository.ExerciseRepository;
import com.fitPass.demo.service.ExerciseService;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.UserService;

import java.time.LocalDateTime;
import java.util.Set;

@Service
public class ExerciseServiceImpl implements ExerciseService {

    @Autowired
    ExerciseRepository exerciseRepository;
    @Autowired
    UserService userService;
    @Autowired
    FacilityService facilityService;

    @Override
    public Exercise save(ExerciseDTO exerciseDTO) {
        User user = userService.findById(exerciseDTO.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Facility facility = facilityService.findById(exerciseDTO.getFacilityId())
                .orElseThrow(() -> new IllegalArgumentException("Facility not found"));

        LocalDateTime exerciseFrom = exerciseDTO.getFromDate();
        LocalDateTime exerciseUntil = exerciseDTO.getUntilDate();
        boolean foundDay = false;

        Set<WorkDay> workdays = facility.getWorkDays();

        // Loop through workdays to find a matching day and time slot
        for (WorkDay w : workdays) {
            LocalDateTime workDayStart = LocalDateTime.of(w.getValidFrom(), w.getFrom());
            LocalDateTime workDayEnd = LocalDateTime.of(w.getValidFrom(), w.getUntil());

            System.out.println("WorkDay: " + w.getValidFrom() + " " + workDayStart + " to " + workDayEnd);
            System.out.println("Exercise: " + exerciseDTO.getFromDate() + " to " + exerciseDTO.getUntilDate());
            System.out.println("Exercise: " + w.getDayOfWeek() + " to " + exerciseFrom.getDayOfWeek());
            System.out.println("Exercise: " + workDayEnd.toLocalTime() + " to " + exerciseFrom.toLocalTime());
            System.out.println("Exercise: " + workDayStart.toLocalTime() + " to " + exerciseUntil.toLocalTime());

            // Check for overlapping time slot on the same day
            if (!workDayEnd.toLocalTime().isBefore(exerciseFrom.toLocalTime()) &&
                    !workDayStart.toLocalTime().isAfter(exerciseUntil.toLocalTime())) {
                foundDay = true;
                break;
            }
        }

        if (foundDay) {
            Exercise exercise = new Exercise(exerciseFrom, exerciseUntil, user, facility);
            exerciseRepository.save(exercise);
            return exercise;
        } else {
            throw new IllegalArgumentException("No matching workday found for the given exercise dates and times.");
        }
    }

}
