package com.yoga_project.yoga_studio.config.repository;

import com.yoga_project.yoga_studio.config.models.Booking;
import com.yoga_project.yoga_studio.config.models.User;
import com.yoga_project.yoga_studio.config.models.YogaClass;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByYogaClass(YogaClass yogaClass);
    Optional<Booking> findByUserAndYogaClass(User user, YogaClass yogaClass);
    Optional<Booking> findByUser_UsernameAndYogaClass_Id(String username, Long yogaClassId);
    List<Booking> findByUserUsernameOrderByYogaClassTimeAsc(String username);



    boolean existsByUserAndYogaClass(User user, YogaClass yogaClass);

    long countByYogaClassAndCancelledFalse(YogaClass yogaClass);


}
