package com.example.demo.kafka;


import com.example.demo.event.BookingCancelledEvent;
import com.example.demo.event.BookingCreatedEvent;
import com.example.demo.event.BookingEventQueue;

public class Producer {
    public void bookingCreated(String bookingId) {
        BookingCreatedEvent event = new BookingCreatedEvent(bookingId);
        send(event);
    }
    public void bookingCancelled(String bookingId) {
        BookingCancelledEvent event = new BookingCancelledEvent(bookingId);
        send(event);
    }
    public void send(Object event) {
        try {
            BookingEventQueue.QUEUE.put(event);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}