package com.fitPass.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fitPass.demo.model.entity.Discipline;

public interface DisciplineRepository extends JpaRepository<Discipline, Long> {
    Discipline findByName(String name);
    void deleteById(Long id);
}
