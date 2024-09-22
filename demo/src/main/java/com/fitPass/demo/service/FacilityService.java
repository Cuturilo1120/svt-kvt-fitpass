package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.FacilityDTO;
import com.fitPass.demo.model.entity.Facility;

import java.util.List;
import java.util.Optional;

public interface FacilityService {

    public Facility createFacility(FacilityDTO facilityDTO);

    FacilityDTO save(Facility facility);
    void deleteById(Long id);

    Optional<Facility> findByAddress(String adress);
    Optional<Facility> findById(Long id);

    List<FacilityDTO> findAll();
}
