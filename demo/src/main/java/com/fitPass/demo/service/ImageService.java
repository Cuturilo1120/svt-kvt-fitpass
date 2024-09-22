package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.Image;

import java.util.Optional;
import java.util.Set;

public interface ImageService {
    Optional<Image> findByPath(String path);
    Optional<Image> findById(Long id);
    Image save(Image image);
    void deleteById(Long id);
    void deleteAllById(Set<Image> images);

}
