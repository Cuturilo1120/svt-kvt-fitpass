package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Manages;

import java.util.List;

public interface ManagesRepository extends JpaRepository<Manages, Long> {
    Manages findByUserId(Long id);
    List<Manages> findAllByFacilityId(Long id);
    Manages findByUserIdAndFacilityId(Long userId, Long facilityId);
    void delete(Manages manages);
}
