package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.RateDTO;
import com.fitPass.demo.model.entity.Rate;

import java.util.List;
import java.util.Optional;

public interface RateService {

    public List<Rate> findAll();
    public Optional<Rate> findById(Long id);
    public Rate create(RateDTO rateDTO);
}
