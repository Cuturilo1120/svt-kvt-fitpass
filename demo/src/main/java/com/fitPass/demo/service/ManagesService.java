package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.ManagesDTO;
import com.fitPass.demo.model.entity.Manages;

import java.util.List;

public interface ManagesService {

    Manages findByUserId(Long id);
    List<Manages> findAllByFacilityId(Long id);
    void delete(ManagesDTO managesDTO);
    Manages create(ManagesDTO manages);

    Manages findByUserIdAndFacilityId(Long userId, Long facilityId);

}
