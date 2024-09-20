package com.fitPass.demo.service.Impl;

import com.fitPass.demo.repository.FacilityRepository;
import com.fitPass.demo.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FacilityServiceImpl implements FacilityService {

    @Autowired
    FacilityRepository facilityRepository;
}
