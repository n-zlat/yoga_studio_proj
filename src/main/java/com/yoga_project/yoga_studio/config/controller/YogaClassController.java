package com.yoga_project.yoga_studio.config.controller;

import com.yoga_project.yoga_studio.config.DTOs.YogaClassResponseDTO;
import com.yoga_project.yoga_studio.config.services.BookingService;
import com.yoga_project.yoga_studio.config.services.YogaClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class YogaClassController {

    private final YogaClassService yogaClassService;
    private final BookingService bookingService;

    @GetMapping("/classes/{id}")
    public String showClassDetails(@PathVariable Long id, Model model, Principal principal) {
        YogaClassResponseDTO yogaClass = yogaClassService.getClassById(id);
        model.addAttribute("class", yogaClass);

        boolean isBooked = false;
        if (principal != null) {
            isBooked = bookingService.isUserBookedForClass(principal.getName(), id);
        }
        model.addAttribute("isBooked", isBooked);

        return "class-details";
    }

    // Show Upcoming Classes on Landing
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("classes", yogaClassService.getUpcomingClasses());
        return "index";
    }

    // All Classes List
    @GetMapping("/classes")
    public String showClasses(Model model) {
        model.addAttribute("classes", yogaClassService.getAllClasses());
        return "classes";
    }
}