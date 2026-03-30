package com.yoga_project.yoga_studio.config.services;

import com.yoga_project.yoga_studio.config.DTOs.BookingResponseDTO;
import com.yoga_project.yoga_studio.config.DTOs.YogaClassResponseDTO;
import com.yoga_project.yoga_studio.config.mappers.YogaClassMapper;
import com.yoga_project.yoga_studio.config.models.Booking;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.models.YogaClass;
import com.yoga_project.yoga_studio.config.repository.BookingRepository;
import com.yoga_project.yoga_studio.config.repository.YogaClassRepository;
import jakarta.transaction.Transactional;
import com.yoga_project.yoga_studio.config.mappers.BookingMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final YogaClassRepository yogaClassRepo;
    private final BookingRepository bookingRepository;


    public boolean isUserBookedForClass(String username, Long classId) {
        return bookingRepo.findByUser_UsernameAndYogaClass_Id(username, classId)
                .map(booking -> !booking.isCancelled())
                .orElse(false);
    }

    @Transactional
    public BookingResponseDTO bookClass(User user, Long yogaClassId) {
        YogaClass yogaClass = yogaClassRepo.findById(yogaClassId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        Optional<Booking> existingBooking = bookingRepo.findByUserAndYogaClass(user, yogaClass);
        if (existingBooking.isPresent() && !existingBooking.get().isCancelled()) {
            throw new RuntimeException("You have already booked this class");
        }

        if (yogaClass.getBookedPlaces() >= yogaClass.getCapacity()) {
            throw new RuntimeException("Class is full");
        }

        Booking booking = existingBooking.orElse(new Booking());
        booking.setUser(user);
        booking.setYogaClass(yogaClass);
        booking.setCancelled(false);
        booking.setCancelledAt(null);

        if (booking.getId() == null) {
            booking.setBookedAt(LocalDateTime.now());
        }

        yogaClass.setBookedPlaces(yogaClass.getBookedPlaces() + 1);
        yogaClassRepo.save(yogaClass);

        Booking saved = bookingRepo.save(booking);
        return BookingMapper.toDTO(saved);
    }

    @Transactional
    public void cancelBooking(User user, Long yogaClassId) {
        YogaClass yogaClass = yogaClassRepo.findById(yogaClassId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        Booking booking = bookingRepo.findByUserAndYogaClass(user, yogaClass)
                .filter(b -> !b.isCancelled())
                .orElseThrow(() -> new RuntimeException("No active booking found to cancel"));

        booking.setCancelled(true);
        booking.setCancelledAt(LocalDateTime.now());
        bookingRepo.save(booking);

        if (yogaClass.getBookedPlaces() > 0) {
            yogaClass.setBookedPlaces(yogaClass.getBookedPlaces() - 1);
            yogaClassRepo.save(yogaClass);
        }
    }


    // Retrieve all bookings for a user
    @GetMapping("/my-bookings")
    public String showMyBookings(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        List<YogaClassResponseDTO> myClasses = getBookedClassesForUser(principal.getName());

        model.addAttribute("myClasses", myClasses);
        return "my-bookings";
    }

    private List<YogaClassResponseDTO> getBookedClassesForUser(String username) {
        return bookingRepository.findByUserUsernameOrderByYogaClassTimeAsc(username)
                .stream()
                .filter(booking -> !booking.isCancelled())
                .map(Booking::getYogaClass)
                .map(YogaClassMapper::toDTO)
                .collect(Collectors.toList());
    }
}