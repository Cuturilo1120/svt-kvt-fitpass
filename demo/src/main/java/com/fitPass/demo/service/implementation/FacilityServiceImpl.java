package com.fitPass.demo.service.implementation;

import com.fitPass.demo.repository.FacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.*;
import com.fitPass.demo.model.entity.*;
import com.fitPass.demo.service.*;

import java.time.LocalDate;
import java.util.*;

@Service
public class FacilityServiceImpl implements FacilityService {

    @Autowired
    private FacilityRepository facilityRepository;

    @Autowired
    private WorkDayService workDayService;

    @Autowired
    private DisciplineService disciplineService;

    @Autowired
    ImageService imageService;

    @Autowired
    RateService rateService;


    @Override
    public Optional<Facility> findById(Long id) {
        return facilityRepository.findById(id);
    }


    private Discipline mapToDiscipline(DisciplineDTO disciplineDTO, Facility facility) {
        Discipline discipline = new Discipline();
        discipline.setId(disciplineDTO.getId()); // Assuming the id might be set or it's auto-generated
        discipline.setName(disciplineDTO.getName());
        discipline.setByFacility(facility);
        return discipline;
    }

    private WorkDay mapToWorkDay(WorkDayDTO workDayDTO, Facility facility) {
        WorkDay workDay = new WorkDay();
        workDay.setId(workDayDTO.getId()); // Assuming the id might be set or it's auto-generated
        workDay.setValidFrom(workDayDTO.getValidFrom());
        workDay.setDayOfWeek(workDayDTO.getDay());
        workDay.setFrom(workDayDTO.getFromTime());
        workDay.setUntil(workDayDTO.getUntilTime());
        workDay.setFacility(facility);
        return workDay;
    }

    private Image mapToImage(ImageDTO imageDTO, Facility facility) {
        Image image = new Image();
        image.setId(imageDTO.getId()); // Assuming the id might be set or it's auto-generated
        image.setPath(imageDTO.getPath());
        image.setBelongsToFacility(facility);
        return image;
    }

    @Override
    public Facility createFacility(FacilityDTO facilityDTO) {
        Facility facility = new Facility();
        Optional<Facility> foundFacility = Optional.empty();
        if(facilityDTO.getId() != null){
            foundFacility = facilityRepository.findById(facilityDTO.getId());
        }
        if(foundFacility.isPresent()){
            facility.setId(facilityDTO.getId());
        }
        facility.setName(facilityDTO.getFacilityName());
        facility.setDescription(facilityDTO.getDescription());
        facility.setAddress(facilityDTO.getAddress());
        facility.setCreatedAt(LocalDate.now());
        facility.setCity(facilityDTO.getCity());
        facility.setActive(true);


        if(facilityDTO.getDisciplines() != null){
            Set<Discipline> disciplines = new HashSet<>();
            for (DisciplineDTO disDTO : facilityDTO.getDisciplines()) {
                Discipline discipline = mapToDiscipline(disDTO, facility);
                disciplines.add(discipline);
            }
            facility.setDisciplines(disciplines);
        }

        if(foundFacility.isPresent()) {
            Set<Discipline> disciplinesForDelete = new HashSet<>();
            for (Discipline d : foundFacility.get().getDisciplines()) {
                boolean found = false;
                for (Discipline dd : facility.getDisciplines()) {
                    if (d.getByFacility().getId() == dd.getByFacility().getId() && d.getName() == dd.getName()) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    disciplinesForDelete.add(d);
                }
            }
            disciplineService.deleteAllByIds(disciplinesForDelete);
        }



        if(facilityDTO.getWorkDays() != null){
            Set<WorkDay> workDays = new HashSet<>();
            for (WorkDayDTO wdDTO : facilityDTO.getWorkDays()) {
                WorkDay workDay = mapToWorkDay(wdDTO, facility);
                workDays.add(workDay);
            }
            facility.setWorkDays(workDays);
        }

        if(foundFacility.isPresent()) {
            Set<WorkDay> workDaysForDelete = new HashSet<>();
            for (WorkDay d : foundFacility.get().getWorkDays()) {
                boolean found = false;
                for (WorkDay dd : facility.getWorkDays()) {
                    if (d.getFacility().getId() == dd.getFacility().getId() && d.getId() == dd.getId()) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    workDaysForDelete.add(d);
                }
            }
            workDayService.deleteAllById(workDaysForDelete);
        }

//        if(facilityDTO.getImages() != null) {
//            Set<Image> images = new HashSet<>();
//            for (ImageDTO imgDTO : facilityDTO.getImages()) {
//                Image image = mapToImage(imgDTO, facility);
//                images.add(image);
//            }
//            facility.setImages(images);
//        }

//        if(foundFacility.isPresent()) {
//            if(facility.getImages().size() > 1){
//                Set<Image> imagesForDelete = new HashSet<>();
//                for (Image image : foundFacility.get().getImages()) {
//                    boolean found = false;
//                    for (Image facilityImage : facility.getImages()) {
//                        if (image.getBelongsToFacility().getId() == facilityImage.getBelongsToFacility().getId() && image.getId() == facilityImage.getId()) {
//                            found = true;
//                            break;
//                        }
//                    }
//                    if (!found) {
//                        imagesForDelete.add(image);
//                    }
//
//                }
//                imageService.deleteAllById(imagesForDelete);
//            }
//        }

        return this.facilityRepository.save(facility);
    }

    @Override
    public FacilityDTO save(Facility facility) {
        this.facilityRepository.save(facility);
        return null;
    }

    public Double calculateRating(FacilityDTO f){
        Double totalRating = 0.0;
        int brojac = 0;
        Set<ReviewDTO> reviews = f.getReviews();
        for(ReviewDTO r : reviews){
            Optional<Rate> rate = rateService.findById(r.getRate().getId());
            if (rate.isPresent()) {
                Rate rateC = rate.get();
                totalRating += (double)(rateC.getEquipment() + rateC.getHygene() + rateC.getStaff() + rateC.getSpace());
                brojac++;
            }
        }
        if(brojac != 0){
            brojac *= 4;
            totalRating /= brojac;
        }
        return totalRating;
    }

    @Override
    public void deleteById(Long id) {
        facilityRepository.deleteById(id);
    }

    @Override
    public Optional<Facility> findByAddress(String adress) {
        return facilityRepository.findFirstByAddress(adress);
    }


    @Override
    public List<FacilityDTO> findAll() {
        List<FacilityDTO> facilityDTOS = new ArrayList<>();
        List<Facility> facilities = facilityRepository.findAll();
        for(Facility fac : facilities){
            FacilityDTO facilityDTO = new FacilityDTO(fac);
            if(facilityDTO.getReviews() != null){
                Double totalRating = calculateRating(facilityDTO);
                facilityDTO.setTotalRating(totalRating);
                if(fac.getTotalRating() == null || facilityDTO.getTotalRating() != fac.getTotalRating()){
                    fac.setTotalRating(totalRating);
                    facilityRepository.save((fac));
                }

            }
            facilityDTOS.add(facilityDTO);
        }
        return facilityDTOS;
    }

}
