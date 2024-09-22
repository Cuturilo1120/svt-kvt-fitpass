package com.fitPass.demo.service.Impl;

import com.fitPass.demo.model.dto.FacilityDTO;
import com.fitPass.demo.model.dto.WorkDayDTO;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.WorkDay;
import com.fitPass.demo.repository.FacilityRepository;
import com.fitPass.demo.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacilityServiceImpl implements FacilityService {

    @Autowired
    FacilityRepository facilityRepository;

    @Override
    public List<FacilityDTO> getAllFacilities() {
        return facilityRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public FacilityDTO getFacilityById(Long id) {
        Facility facility = facilityRepository.getReferenceById(id);
        return convertToDTO(facility);
    }

    private FacilityDTO convertToDTO(Facility facility) {
        return new FacilityDTO(
                facility.getId(),
                facility.getName(),
                facility.getCity(),
                facility.getAddress(),
                facility.getDescription(),
                facility.getTotalRating(),
                facility.getDisciplines().stream().map(d -> d.getName()).collect(Collectors.toList()),
                facility.getWorkDays().stream().map(this::convertWorkDayToDTO).collect(Collectors.toList())
        );
    }

    private WorkDayDTO convertWorkDayToDTO(WorkDay workDay) {
        return new WorkDayDTO(
                workDay.getValidFrom(),
                workDay.getDay(),
                workDay.getFrom(),
                workDay.getUntil()
        );
    }
}
