package com.yoga_project.yoga_studio.config.util;

import com.yoga_project.yoga_studio.config.models.Blog;
import com.yoga_project.yoga_studio.config.models.Role;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.models.YogaClass;
import com.yoga_project.yoga_studio.config.repository.BlogRepository;
import com.yoga_project.yoga_studio.config.repository.UserRepository;
import com.yoga_project.yoga_studio.config.repository.YogaClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepo;
    private final YogaClassRepository classRepo;
    private final BlogRepository blogRepo; // 1. Inject BlogRepository
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        User admin;
        var existingAdmin = userRepo.findByUsername("admin");
        if (existingAdmin.isEmpty()) {
            admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@zenyoga.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            admin = userRepo.save(admin); // Capture the saved admin with its ID
            System.out.println("DEBUG: Admin user created");
        } else {
            admin = existingAdmin.get();
        }

        if (classRepo.count() == 0) {
            YogaClass hatha = new YogaClass();
            hatha.setClassType("Hatha Yoga");
            hatha.setInstructor("Sarah Jenks");
            hatha.setTime(LocalDateTime.now().plusDays(1).withHour(10).withMinute(0));
            hatha.setCapacity(15);
            hatha.setDuration(60);
            hatha.setPrice("15");
            classRepo.save(hatha);

            YogaClass vinyasa = new YogaClass();
            vinyasa.setClassType("Vinyasa Flow");
            vinyasa.setInstructor("David Miller");
            vinyasa.setTime(LocalDateTime.now().plusDays(2).withHour(18).withMinute(30));
            vinyasa.setCapacity(20);
            vinyasa.setDuration(60);
            vinyasa.setPrice("20");
            classRepo.save(vinyasa);
        }

        if (blogRepo.count() == 0) {
            Blog post1 = new Blog();
            post1.setTitle("5 Benefits of Morning Yoga");
            post1.setContent("Starting your day with yoga can improve your focus...");
            post1.setCreatedAt(LocalDateTime.now().minusDays(2));

            post1.setAuthor("Sarah Jenks");
             post1.setAuthorUser(admin);

            blogRepo.save(post1);

            Blog post2 = new Blog();
            post2.setTitle("Understanding Vinyasa Flow");
            post2.setContent("Vinyasa is a style of yoga...");
            post2.setCreatedAt(LocalDateTime.now().minusHours(5));
            post2.setAuthor("David Miller");
            post2.setAuthorUser(admin);

            blogRepo.save(post2);

            System.out.println("DEBUG: Sample blog posts initialized.");
        }
    }
}