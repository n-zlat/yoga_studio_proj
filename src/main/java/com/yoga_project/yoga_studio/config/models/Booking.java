package com.yoga_project.yoga_studio.config.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(
                name = "uk_user_yogaclass",
                columnNames = {"user_id", "yoga_class_id"}
                )
        },
        indexes = {
                @Index(name = "idx_booking_user", columnList = "user_id"),
                @Index(name = "idx_booking_class", columnList = "yoga_class_id")
        }
)
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotNull
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "yoga_class_id", nullable = false)
    private YogaClass yogaClass;

    @NotNull
    @Column(nullable = false, updatable = false)
    LocalDateTime bookedAt;

    @Column(nullable = false)
    private boolean cancelled = false;

    @Column
    private LocalDateTime cancelledAt;


    //constructor
    public Booking() {}

    public Booking(User user, YogaClass yogaClass) {
        this.user = user;
        this.yogaClass = yogaClass;
        this.cancelled = false;

    }


    @PrePersist
    protected void onCreate() {
        bookedAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return !cancelled;
    }


    //g+s
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public YogaClass getYogaClass() {
        return yogaClass;
    }
    public void setYogaClass(YogaClass yogaClass) {
        this.yogaClass = yogaClass;
    }


    public LocalDateTime getBookedAt() {
        return bookedAt;
    }
    public void setBookedAt(LocalDateTime bookedAt) {
        this.bookedAt = bookedAt;
    }

    public boolean isCancelled() {
        return cancelled;
    }
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public LocalDateTime getCancelledAt() {
        return cancelledAt;
    }
    public void setCancelledAt(LocalDateTime cancelledAt) {
        this.cancelledAt = cancelledAt;
    }


}
