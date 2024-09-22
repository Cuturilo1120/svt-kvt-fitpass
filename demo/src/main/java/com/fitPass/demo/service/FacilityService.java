package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.FacilityDTO;

import java.util.List;

public interface FacilityService {

    List<FacilityDTO> getAllFacilities();

    FacilityDTO getFacilityById(Long id);
}
