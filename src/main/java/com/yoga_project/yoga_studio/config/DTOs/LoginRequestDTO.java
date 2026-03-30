package com.yoga_project.yoga_studio.config.DTOs;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {
    private String email;
    private String password;

}
