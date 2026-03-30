package com.yoga_project.yoga_studio.config.DTOs;

import lombok.*;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {
    private Long id;
    private Long userId;
    private Long yogaClassId;
    private String classType;
    private String instructor;
    private LocalDateTime bookingDate;

}
