package com.yoga_project.yoga_studio.config.mappers;

import com.yoga_project.yoga_studio.config.DTOs.BookingCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.BookingResponseDTO;

import com.yoga_project.yoga_studio.config.models.Booking;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.models.YogaClass;

import java.time.LocalDateTime;

import java.util.List;
import java.util.stream.Collectors;


public class BookingMapper {
    //Booking Entity to Booking Response DTO
    public static BookingResponseDTO toDTO(Booking booking){
        return BookingResponseDTO.builder()
                .id(booking.getId())
                .userId(booking.getUser().getId())
                .yogaClassId(booking.getYogaClass().getId())
                .classType(booking.getYogaClass().getClassType())
                .instructor(booking.getYogaClass().getInstructor())
                .bookingDate(booking.getBookedAt())
                .build();

    }

    //Create DTO to BookingEntity
    public static Booking toEntity(BookingCreateDTO bookingCreateDTO, User user, YogaClass yogaClass){
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setYogaClass(yogaClass);
        booking.setBookedAt(LocalDateTime.now());

        return booking;

    }

    //List mapping
    public static List<BookingResponseDTO> toDTOList(List<Booking> bookingList){
        return bookingList.stream()
                .map(BookingMapper::toDTO)
                .collect(Collectors.toList());

    }


}
