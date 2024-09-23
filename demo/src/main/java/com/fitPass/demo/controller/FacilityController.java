package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.FacilityDTO;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/facilities")
public class FacilityController {

    @Autowired
    private FacilityService facilityService;

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<FacilityDTO> getOne(@PathVariable Long id){
        Optional<Facility> facility= facilityService.findById(id);
        if(!facility.isPresent()){
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }
        FacilityDTO facilityDTO = new FacilityDTO(facility.get());
        return new ResponseEntity<>(facilityDTO,HttpStatus.ACCEPTED);
    }

    @GetMapping
    public ResponseEntity<List<FacilityDTO>> getAll(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String discipline,
            @RequestParam(required = false) Float minRating,
            @RequestParam(required = false) Float maxRating) {

        List<FacilityDTO> facilities = facilityService.findAll(); // Fetch all facilities first

        // Apply filters here based on parameters
        facilities = facilities.stream()
                .filter(facility -> (city == null || facility.getCity().toLowerCase().contains(city.toLowerCase())))
                .filter(facility -> (discipline == null || facility.getDisciplines().stream().anyMatch(d -> d.getName().toLowerCase().contains(discipline.toLowerCase()))))
                .filter(facility -> (minRating == null || facility.getTotalRating() >= minRating))
                .filter(facility -> (maxRating == null || facility.getTotalRating() <= maxRating))
                .collect(Collectors.toList());

        if (facilities.isEmpty()) {
            return ResponseEntity.ok().body(new ArrayList<>());
        }
        return ResponseEntity.ok().body(facilities);
    }



    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacilityDTO> createFacility(
            @RequestBody @Validated FacilityDTO facilityDTO, HttpServletResponse response) {

        Optional<Facility> facility = facilityService.findByAddress(facilityDTO.getAddress());
        if (facility.isPresent()) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        if (facilityDTO.getDisciplines() == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        if (facilityDTO.getWorkDays() == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        Facility createdFacility = facilityService.createFacility(facilityDTO);
        FacilityDTO facilityDTO1 = new FacilityDTO(createdFacility);
        return new ResponseEntity<>(facilityDTO1, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacilityDTO> updateFacility(@RequestBody @Validated FacilityDTO facilityDTO) {
        Optional<Facility> facility = facilityService.findById(facilityDTO.getId());
        if(!facility.isPresent()){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }


        Facility createdFacility = facilityService.createFacility(facilityDTO);
        FacilityDTO facilityDTO1 = new FacilityDTO(createdFacility);
        return new ResponseEntity<>(facilityDTO1, HttpStatus.CREATED);
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacilityDTO> deleteFacility(@RequestBody @Validated FacilityDTO facilityDTO) {
        Optional<Facility> facility = facilityService.findById(facilityDTO.getId());
        if(!facility.isPresent()){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        facilityService.deleteById(facilityDTO.getId());
        return new ResponseEntity<>(facilityDTO, HttpStatus.OK);
    }


}
