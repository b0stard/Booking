package com.example.demo.repository;

import com.example.demo.model.Booking;
import com.example.demo.model.BookingStatus;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Override
    @NonNull
    Optional<Booking> findById(@NonNull Long id);
    @Override
    void deleteById(@NonNull Long id);
    boolean existsByResourceIdAndResourceTypeAndStatus(
            Long resourceId,
            String resourceType,
            BookingStatus status
    );
}
