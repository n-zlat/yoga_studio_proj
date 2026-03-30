package com.yoga_project.yoga_studio.config.controller;

import com.yoga_project.yoga_studio.config.DTOs.YogaClassResponseDTO;
import com.yoga_project.yoga_studio.config.mappers.YogaClassMapper;
import com.yoga_project.yoga_studio.config.models.Booking;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.repository.BookingRepository;
import com.yoga_project.yoga_studio.config.services.BookingService;
import com.yoga_project.yoga_studio.config.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final BookingRepository bookingRepository;

    //Booking a Class
    @PostMapping("/book/{yogaClassId}")
    public String bookClass(@PathVariable Long yogaClassId, Principal principal) {
        User user = userService.findByUsername(principal.getName());

        try {
            bookingService.bookClass(user, yogaClassId);
            return "redirect:/classes/" + yogaClassId + "?success=Class booked successfully";
        } catch (RuntimeException e) {
            return "redirect:/classes/" + yogaClassId + "?error=" + e.getMessage();
        }
    }

    //Cancel a Booking
    @PostMapping("/cancel/{yogaClassId}")
    public String cancelBooking(@PathVariable Long yogaClassId, Principal principal) {
        User user = userService.findByUsername(principal.getName());

        try {
            bookingService.cancelBooking(user, yogaClassId);
            return "redirect:/classes/" + yogaClassId + "?success=Booking cancelled successfully";
        } catch (RuntimeException e) {
            return "redirect:/classes/" + yogaClassId + "?error=" + e.getMessage();
        }
    }


    //Users Bookings
    @GetMapping("/my-bookings")
    public String showMyBookings(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        List<YogaClassResponseDTO> myClasses = getBookedClassesForUser(principal.getName());

        model.addAttribute("myClasses", myClasses);
        return "my-bookings";
    }

    public List<YogaClassResponseDTO> getBookedClassesForUser(String username) {
        return bookingRepository.findByUserUsernameOrderByYogaClassTimeAsc(username)
                .stream()
                .filter(booking -> !booking.isCancelled()) // Only show active bookings
                .map(Booking::getYogaClass)
                .map(YogaClassMapper::toDTO)
                .collect(Collectors.toList());
    }
}
