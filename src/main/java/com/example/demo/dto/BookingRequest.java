package com.example.demo.dto;

import java.time.LocalDateTime;
public class BookingRequest {
    private Long resourceId;
    private String resourceType;
    private Long userId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    public BookingRequest() {
    }
    public BookingRequest(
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
    }
    public Long getResourceId() {
        return resourceId;
    }
    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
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
}
