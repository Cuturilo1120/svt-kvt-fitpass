package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Image;

import java.util.Optional;

public interface ImageRepository extends JpaRepository<Image, Long> {
    Optional<Image> findByPath(String path);
    Optional<Image> findById(Long id);
}
