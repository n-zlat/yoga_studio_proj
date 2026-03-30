package com.yoga_project.yoga_studio.config.mappers;

import com.yoga_project.yoga_studio.config.DTOs.AuthResponseDTO;
import com.yoga_project.yoga_studio.config.models.User;

public class AuthMapper {
    public static AuthResponseDTO toDTO(String token, User user) {
        return AuthResponseDTO.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}
