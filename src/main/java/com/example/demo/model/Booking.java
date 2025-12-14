package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long resourceId;
    @Column(nullable = false)
    private String resourceType;
    @Column(nullable = false)
    private Long userId;
    @Column(nullable = false)
    private LocalDateTime startDate;
    @Column(nullable = false)
    private LocalDateTime endDate;
    @Column(nullable = false)
    private BookingStatus status;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    public Booking() {
    }
    public Booking(
            Long resourceId,
            String resourceType,
            Long userId,
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {
        this.resourceId = resourceId;
        this.resourceType = resourceType;
        this.userId = userId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = BookingStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }
    public void cancel() {
        this.status = BookingStatus.CANCELLED;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getResourceId() {
        return resourceId;
    }
    public void setResourceId(Long id) {
        this.resourceId = id;
    }
    public String getResourceType() {
        return resourceType;
    }
    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public LocalDateTime getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    public LocalDateTime getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    public BookingStatus getStatus() {
        return status;
    }
    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}
