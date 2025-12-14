package com.example.demo.kafka;

import com.example.demo.event.BookingCancelledEvent;
import com.example.demo.event.BookingCreatedEvent;
import com.example.demo.event.BookingEventQueue;

public class Consumer {
    public void run() {
        while (true) {
            try {
                Object event = BookingEventQueue.QUEUE.take();
                if (event instanceof BookingCreatedEvent createdEvent) {
                    System.out.println("Создание бронирования: " + createdEvent.bookingId);
                }
                if (event instanceof BookingCancelledEvent cancelledEvent) {
                    System.out.println("Отмена бронирования: " + cancelledEvent.bookingId);
                }
            }catch (InterruptedException e) {
                break;
            }
        }
    }
}