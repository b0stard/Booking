package com.example.demo.dto;
import java.time.LocalDateTime;

public class BookingResponse {
    private Long bookingId;
    private Long resourceId;
    private String resourceType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Long userId;
    private String status;
    private LocalDateTime createdAt;
}