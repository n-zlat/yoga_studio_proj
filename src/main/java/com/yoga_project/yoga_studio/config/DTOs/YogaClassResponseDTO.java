package com.yoga_project.yoga_studio.config.DTOs;
import lombok.*;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class YogaClassResponseDTO {
    private Long id;
    private String classType;
    private String instructor;
    private LocalDateTime time;
    private int duration;
    private String price;
    private int capacity;
    private int bookedPlaces;

}
