package com.example.demo.event;

public class BookingCancelledEvent {
    public final String bookingId;
    public BookingCancelledEvent(String bookingId) {
        this.bookingId = bookingId;
    }
}
