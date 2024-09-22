package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.ManagesDTO;
import com.fitPass.demo.model.entity.Facility;
import com.fitPass.demo.model.entity.Manages;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.repository.ManagesRepository;
import com.fitPass.demo.service.FacilityService;
import com.fitPass.demo.service.ManagesService;
import com.fitPass.demo.service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ManagesServiceImpl implements ManagesService {


    @Autowired
    ManagesRepository managesRepository;
    @Autowired
    UserService userService;
    @Autowired
    FacilityService facilityService;

    @Override
    public Manages findByUserId(Long id) {
        return managesRepository.findByUserId(id);
    }

    @Override
    public List<Manages> findAllByFacilityId(Long id) {
        return managesRepository.findAllByFacilityId(id);
    }

    @Override
    public void delete(ManagesDTO managesDTO) {
        Manages manage = this.findByUserIdAndFacilityId(managesDTO.getUserId(), managesDTO.getFacilityId());
        if (manage != null) {
            this.managesRepository.delete(manage);
            List<Manages> managesList = managesRepository.findAllByFacilityId(managesDTO.getFacilityId());
            if (managesList.isEmpty()) {
                Optional<Facility> facility1 = facilityService.findById(managesDTO.getFacilityId());
                if (facility1.isPresent()) {
                    facility1.get().setActive(false);
                    facilityService.save(facility1.get());
                }
            }
        }
    }

    @Override
    public Manages create(ManagesDTO manages) {
        Manages manages1 = new Manages();
        Optional<Facility> facility = facilityService.findById(manages.getFacilityId());
        Optional<User> user = userService.findById(manages.getUserId());
        Facility facility1 = facility.get();

        if(facility.isPresent()){
            manages1.setFacility(facility1);
            if (!(facility1.isActive())) {
                facility1.setActive(true);
                facilityService.save(facility1);
            }
        }
        if(user.isPresent()){
            manages1.setUser(user.get());
        }
        manages1.setStartDate(LocalDate.now());
        return this.managesRepository.save(manages1);



    }

    @Override
    public Manages findByUserIdAndFacilityId(Long userId, Long facilityId) {
        return this.managesRepository.findByUserIdAndFacilityId(userId,facilityId);
    }

}
