package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.RateDTO;
import com.fitPass.demo.model.entity.Rate;
import com.fitPass.demo.repository.RateRepository;
import com.fitPass.demo.service.RateService;

import java.util.List;
import java.util.Optional;

@Service
public class RateServiceImpl implements RateService {

    @Autowired
    RateRepository rateRepository;

    @Override
    public List<Rate> findAll() {
        return rateRepository.findAll();
    }
    @Override
    public Optional<Rate> findById(Long id) {
        return rateRepository.findById(id);
    }

    @Override
    public Rate create(RateDTO rateDTO) {
        Rate rate = new Rate();
        rate.setEquipment(rateDTO.getEquipment());
        rate.setHygene(rateDTO.getHygene());
        rate.setStaff(rateDTO.getStaff());
        rate.setSpace(rateDTO.getSpace());
        return rateRepository.save(rate);
    }

}
