package com.bookingflow.infrastructure.adapter.out.persistence;

import com.bookingflow.domain.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataBookingRepository extends JpaRepository<BookingEntity, UUID> {
    List<BookingEntity> findByBusinessIdAndStatus(UUID businessId, BookingStatus status);
}
