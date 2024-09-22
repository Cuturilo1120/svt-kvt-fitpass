package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Rate;

public interface RateRepository extends JpaRepository<Rate, Long> {
}
