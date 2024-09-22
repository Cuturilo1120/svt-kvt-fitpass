package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.Discipline;

import java.util.Set;

public interface DisciplineService {

    Discipline findByName(String name);
    void deleteById(Long id);
    void deleteAllByIds(Set<Discipline> disciplines);

}
