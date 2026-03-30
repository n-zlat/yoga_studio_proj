package com.yoga_project.yoga_studio.config.mappers;

import com.yoga_project.yoga_studio.config.DTOs.UserCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.UserResponseDTO;
import com.yoga_project.yoga_studio.config.models.User;

import java.util.List;
import java.util.stream.Collectors;


public class UserMapper {
    //User Entity to User Response DTO
    public static UserResponseDTO toDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();

    }

    //User Create DTO to User Entity
    public static User toEntity(UserCreateDTO userCreateDTO) {
        User user = new User();
        user.setUsername(userCreateDTO.getUsername());
        user.setEmail(userCreateDTO.getEmail());
        user.setPassword(userCreateDTO.getPassword());

        return user;

    }

    //List mapping
    public static List<UserResponseDTO> toDTOList(List<User> userList) {
        return userList.stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }


}
