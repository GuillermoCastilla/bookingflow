package com.bookingflow.domain.port.out;

import com.bookingflow.domain.model.Booking;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookingRepositoryPort {
    Booking save(Booking booking);
    List<Booking> findConfirmedByBusiness(UUID businessId);
    Optional<Booking> findById(UUID id);
}
