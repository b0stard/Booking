package com.example.demo.service;
import com.example.demo.exception.BookingValidationException;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingStatus;
import com.example.demo.repository.BookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    @Transactional
    public Booking create(Booking booking) {
        if (booking.getStartDate().isAfter(booking.getEndDate())) {
            throw new BookingValidationException("Дата начала не может быть после даты окончания");
        }
        booking.setStatus(BookingStatus.CREATED);
        return bookingRepository.save(booking);
    }
    public Booking findById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Бронирование не нашлось"));
    }
    public List<Booking> findAll() {
        try {
            return bookingRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при поиске всех бронирований",e);
        }
    }
    @Transactional
    public Booking update(Long id, Booking updatedBooking) {
        Booking existing = findById(id);
        existing.setResourceId(updatedBooking.getResourceId());
        existing.setResourceType(updatedBooking.getResourceType());
        existing.setStartDate(updatedBooking.getStartDate());
        existing.setEndDate(updatedBooking.getEndDate());
        return bookingRepository.save(existing);
    }
    @Transactional
    public void delete(Long id) {
        try {
            bookingRepository.deleteById(id);
        }catch (Exception e) {
            throw new RuntimeException("Не удалось удалить бронирование",e);
        }
    }
}
