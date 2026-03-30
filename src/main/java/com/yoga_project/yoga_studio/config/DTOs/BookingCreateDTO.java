package com.yoga_project.yoga_studio.config.DTOs;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingCreateDTO {
    private Long userId;
    private Long yogaClassId;

}
