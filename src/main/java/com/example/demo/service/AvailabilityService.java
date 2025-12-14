package com.example.demo.service;

import com.example.demo.model.BookingStatus;
import com.example.demo.repository.BookingRepository;
import org.springframework.stereotype.Service;

@Service
public class AvailabilityService {
    private final BookingRepository bookingRepository;

    public AvailabilityService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    public boolean isAvailable(Long resourceId, String resourceType) {
        return !bookingRepository
                .existsByResourceIdAndResourceTypeAndStatus(
                        resourceId,
                        resourceType,
                        BookingStatus.CREATED
                );
    }
}