package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.FacilityDTO;
import com.fitPass.demo.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/facility")
public class FacilityController {

    @Autowired
    FacilityService facilityService;

    @GetMapping("/list")
    public List<FacilityDTO> getAllFacilities(){
        return facilityService.getAllFacilities();
    }

    @GetMapping("/{id}")
    public FacilityDTO getFacilityById(@PathVariable Long id) {
        return facilityService.getFacilityById(id);
    }


}
