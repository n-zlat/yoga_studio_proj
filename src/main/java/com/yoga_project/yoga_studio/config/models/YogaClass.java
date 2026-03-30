package com.yoga_project.yoga_studio.config.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

@SuppressWarnings("LombokSetterMayBeUsed")
@Entity
@Table(
        name = "yoga_classes",
        indexes = {
                @Index(name = "idx_class_time", columnList = "time"),
                @Index(name = "idx_class_instructor", columnList = "instructor")
        }
)
public class YogaClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 30)
    @Column(nullable = false)
    private String classType;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false)
    private String instructor;

    @NotBlank
    @Column(nullable = false)
    private String price;

    @NotNull(message = "Duration is required")
    @Min(value = 20, message = "Duration must be at least 20 minutes")
    private Integer duration;

    @NotNull(message = "Class time is required")
    @Future(message = "Class time must be in the future")
    @Column(name = "time", nullable = false)
    private LocalDateTime time;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

    @Column(nullable = false)
    private Integer bookedPlaces = 0;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;


    //constructor
    public YogaClass() {
        this.bookedPlaces = 0;
    }

    public YogaClass(String classType, String instructor, String price, int duration, LocalDateTime time, int capacity, Integer bookedPlaces) {
        this.classType = classType;
        this.instructor = instructor;
        this.price = price;
        this.duration = duration;
        this.time = time;
        this.capacity = capacity;
        this.bookedPlaces = bookedPlaces;

    }


    @PrePersist
    private void onCreate() {
        createdAt = LocalDateTime.now();
        if (bookedPlaces == null) {
            bookedPlaces = 0;
        }
    }
    @PreUpdate
    private void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public boolean isFullyBooked() {
        return bookedPlaces >= capacity;
    }

    //g+s
    public Long getId() {

        return id;
    }

    public String getClassType() {

        return classType;
    }
    public void setClassType(String type_of_class) {

        this.classType = type_of_class;
    }

    public String getInstructor() {

        return instructor;
    }
    public void setInstructor(String instructor) {

        this.instructor = instructor;
    }

    public String getPrice() {

        return price;
    }
    public void setPrice(String price) {

        this.price = price;
    }

    public int getDuration() {

        return duration;
    }
    public void setDuration(int duration) {

        this.duration = duration;
    }

    public LocalDateTime getTime() {

        return time;
    }
    public void setTime(LocalDateTime time) {

        this.time = time;
    }

    public int getCapacity() {

        return capacity;
    }
    public void setCapacity(int capacity) {

        this.capacity = capacity;
    }

    public Integer getBookedPlaces() {

        return bookedPlaces;
    }
    public void setBookedPlaces(Integer bookedPlaces) {

        this.bookedPlaces = bookedPlaces;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<Booking> getBookedClasses() {
        return classesBooked;
    }


    //relationships
    @JsonIgnore
    @OneToMany(mappedBy = "yogaClass", cascade = CascadeType.ALL)
    private List<Booking> classesBooked;


}
