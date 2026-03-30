package com.yoga_project.yoga_studio.config.DTOs;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlogCreateDTO {
    private String title;
    private String content;
    private String author;


}
