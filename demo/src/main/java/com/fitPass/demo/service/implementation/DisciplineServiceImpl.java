package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.entity.Discipline;
import com.fitPass.demo.repository.DisciplineRepository;
import com.fitPass.demo.service.DisciplineService;

import java.util.Set;

@Service
public class DisciplineServiceImpl implements DisciplineService {

    @Autowired
    DisciplineRepository disciplineRepository;
    @Override
    public Discipline findByName(String name) {
        return this.disciplineRepository.findByName(name);
    }

    @Override
    public void deleteById(Long id) {
        disciplineRepository.deleteById(id);
    }

    @Override
    public void deleteAllByIds(Set<Discipline> disciplines) {
        for(Discipline d:disciplines){
            deleteById(d.getId());
        }
    }

}
