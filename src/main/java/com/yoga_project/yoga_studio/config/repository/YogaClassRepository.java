package com.yoga_project.yoga_studio.config.repository;

import com.yoga_project.yoga_studio.config.models.YogaClass;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.time.LocalDateTime;

@Repository
public interface YogaClassRepository extends JpaRepository<YogaClass, Long> {
    List<YogaClass> findByTime(LocalDateTime time);
    List<YogaClass> findByInstructor(String instructor);
    List<YogaClass> findByClassType(String classType);
    YogaClass findById(long id);

    List<YogaClass> findByTimeAfter(LocalDateTime timeAfter);
}
