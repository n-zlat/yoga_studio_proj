package com.yoga_project.yoga_studio.config.mappers;

import com.yoga_project.yoga_studio.config.DTOs.YogaClassCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.YogaClassResponseDTO;
import com.yoga_project.yoga_studio.config.models.YogaClass;

import java.util.List;
import java.util.stream.Collectors;


public class YogaClassMapper {
    //YogaClass Entity to YogaClass Response DTO
    public static YogaClassResponseDTO toDTO(YogaClass yogaClass) {
        return YogaClassResponseDTO.builder()
                .id(yogaClass.getId())
                .classType(yogaClass.getClassType())
                .instructor(yogaClass.getInstructor())
                .time(yogaClass.getTime())
                .duration(yogaClass.getDuration())
                .price(yogaClass.getPrice())
                .capacity(yogaClass.getCapacity())
                .bookedPlaces(yogaClass.getBookedPlaces())
                .build();
    }

    //YogaClass Create DTO to YogaClass Entity
    public static YogaClass toEntity(YogaClassCreateDTO yogaClassCreateDTO) {
        YogaClass yogaClass = new YogaClass();
        yogaClass.setClassType(yogaClassCreateDTO.getClassType());
        yogaClass.setInstructor(yogaClassCreateDTO.getInstructor());
        yogaClass.setTime(yogaClassCreateDTO.getTime());
        yogaClass.setDuration(yogaClassCreateDTO.getDuration());
        yogaClass.setPrice(yogaClassCreateDTO.getPrice());
        yogaClass.setCapacity(yogaClassCreateDTO.getCapacity());

        return yogaClass;
    }


    //List Mapping
    public static List<YogaClassResponseDTO> toDTOList(List<YogaClass> yogaClassesList) {
        return yogaClassesList.stream()
                .map(YogaClassMapper::toDTO)
                .collect(Collectors.toList());

    }


}
