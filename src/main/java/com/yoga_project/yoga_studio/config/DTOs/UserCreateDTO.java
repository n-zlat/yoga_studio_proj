package com.yoga_project.yoga_studio.config.DTOs;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateDTO {
    private String username;
    private String email;
    private String password;

}
