package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.WorkDay;

import java.util.Set;

public interface WorkDayService {

    void deleteById(Long id);
    void deleteAllById(Set<WorkDay> workDays);

}
