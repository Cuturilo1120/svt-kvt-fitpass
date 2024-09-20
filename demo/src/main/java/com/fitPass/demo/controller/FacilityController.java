package com.fitPass.demo.controller;

import com.fitPass.demo.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/facility")
public class FacilityController {

    @Autowired
    FacilityService facilityService;


}
