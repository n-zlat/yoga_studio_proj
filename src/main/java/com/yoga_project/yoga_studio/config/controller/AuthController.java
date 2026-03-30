//package controller;
//
//import models.User;
//import services.UserService;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import jakarta.validation.Valid;
//import org.springframework.validation.BindingResult;
//
//
//@Controller
//public class AuthController {
//    @Autowired
//    private UserService userService;
//
//    @GetMapping("/register")
//    public String showRegister(Model model) {
//        model.addAttribute("user", new User());
//
//        return "register";
//
//    }
//
//    @PostMapping("/register")
//    public String register(@Valid @ModelAttribute("user") User user,BindingResult result, Model model) {
//        if (result.hasErrors()) {
//            return "register";
//        }
//
//        try {
//            userService.register(user);
//        } catch (Exception e) {
//            model.addAttribute("error", e.getMessage());
//
//            return "register";
//
//        }
//
//        return "redirect:/login";
//
//
//    }
//    @GetMapping("/login")
//    public String login() {
//        return "login";
//
//    }
//
//}

package com.yoga_project.yoga_studio.config.controller;

import com.yoga_project.yoga_studio.config.DTOs.UserCreateDTO;
import com.yoga_project.yoga_studio.config.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    //Display Reg Page
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userDto", new UserCreateDTO());
        return "register";
    }

    //Reg
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("userDto") UserCreateDTO userDto,
                               BindingResult result,
                               Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        try {
            userService.register(userDto);
        } catch (RuntimeException e) {
            model.addAttribute("registrationError", e.getMessage());
            return "register";
        }

        return "redirect:/login?success";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
}
