package com.example.demo.event;

public class BookingCreatedEvent {
    public final String bookingId;
    public BookingCreatedEvent(String bookingId) {
        this.bookingId = bookingId;
    }
}