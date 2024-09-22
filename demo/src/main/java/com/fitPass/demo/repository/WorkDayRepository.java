package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.WorkDay;

public interface WorkDayRepository extends JpaRepository<WorkDay, Long> {
}
