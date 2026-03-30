package com.yoga_project.yoga_studio.config.services;

import com.yoga_project.yoga_studio.config.DTOs.YogaClassCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.YogaClassResponseDTO;
import com.yoga_project.yoga_studio.config.mappers.YogaClassMapper;
import com.yoga_project.yoga_studio.config.models.YogaClass;
import com.yoga_project.yoga_studio.config.repository.YogaClassRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Transactional
@Service
public class YogaClassService {

    private final YogaClassRepository yogaClassRepo;

    public YogaClassService(YogaClassRepository yogaClassRepo) {
        this.yogaClassRepo = yogaClassRepo;
    }

    //Create Yoga Class)
    public YogaClassResponseDTO createClass(YogaClassCreateDTO dto) {

        YogaClass yogaClass = YogaClassMapper.toEntity(dto);

        YogaClass saved = yogaClassRepo.save(yogaClass);

        return YogaClassMapper.toDTO(saved);
    }

    //Save Created Class
    public void saveClass(YogaClass yogaClass) {
        yogaClassRepo.save(yogaClass);

    }

    //Retrieve All Classes
    public List<YogaClassResponseDTO> getAllClasses() {
        return YogaClassMapper.toDTOList(yogaClassRepo.findAll());
    }

    //Retrieve Upcoming Classes
    public List<YogaClassResponseDTO> getUpcomingClasses() {
        return YogaClassMapper.toDTOList(
                yogaClassRepo.findByTimeAfter(LocalDateTime.now())
        );
    }

    //Find by ID
    public YogaClassResponseDTO getClassById(Long id) {
        YogaClass yogaClass = yogaClassRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        return YogaClassMapper.toDTO(yogaClass);
    }

    //Delete Yoga Class
    public void deleteClass(Long id) {
        yogaClassRepo.deleteById(id);
    }


}