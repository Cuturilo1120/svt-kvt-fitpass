package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.entity.WorkDay;
import com.fitPass.demo.repository.WorkDayRepository;
import com.fitPass.demo.service.WorkDayService;

import java.util.Set;

@Service
public class WorkDayServiceImpl implements WorkDayService {


    @Autowired
    private WorkDayRepository workDayRepository;

    @Override
    public void deleteById(Long id) {
        workDayRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(Set<WorkDay> workDays) {
        for(WorkDay w:workDays){
            deleteById(w.getId());
        }
    }

}
