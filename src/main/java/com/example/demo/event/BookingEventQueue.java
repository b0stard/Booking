package com.example.demo.event;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
public class BookingEventQueue {
    public static final BlockingQueue<Object> QUEUE =
            new LinkedBlockingQueue<>();
}