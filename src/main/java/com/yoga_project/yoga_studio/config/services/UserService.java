package com.yoga_project.yoga_studio.config.services;

import com.yoga_project.yoga_studio.config.DTOs.UserCreateDTO;
import com.yoga_project.yoga_studio.config.DTOs.UserResponseDTO;
import com.yoga_project.yoga_studio.config.models.Role;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.yoga_project.yoga_studio.config.mappers.UserMapper;

import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepo,
                       PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    //Register
    public UserResponseDTO register(UserCreateDTO dto) {

        if (userRepo.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username is taken");
        }

        if (userRepo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email is already in use");
        }

        User user = UserMapper.toEntity(dto);

        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);
        user.setEnabled(true);

        User saved = userRepo.save(user);

        return UserMapper.toDTO(saved);
    }

    //Retrieve All Users
    public List<UserResponseDTO> getAllUsers() {
        return UserMapper.toDTOList(userRepo.findAll());
    }

    //Find by ID
    public UserResponseDTO getUserById(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.toDTO(user);
    }

    //Find by Username
    public User findByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    //Disable User
    public void disableUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(false);
        userRepo.save(user);
    }

    //Delete User
    public void deleteUser(Long userId) {
        userRepo.deleteById(userId);
    }
}