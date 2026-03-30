package com.yoga_project.yoga_studio.config.DTOs;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class YogaClassCreateDTO {
    private String classType;
    private String instructor;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime time;

    private int duration;
    private String price;
    private int capacity;
}