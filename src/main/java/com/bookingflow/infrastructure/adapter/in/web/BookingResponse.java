package com.bookingflow.infrastructure.adapter.in.web;

import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.model.BookingStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record BookingResponse(UUID id, UUID businessId, UUID serviceId, UUID customerId, LocalDateTime start, LocalDateTime end, BookingStatus status) {
    public static BookingResponse from(Booking booking) {
        return new BookingResponse(booking.getId(), booking.getBusinessId(), booking.getServiceId(), booking.getCustomerId(), booking.getTimeSlot().start(), booking.getTimeSlot().end(), booking.getStatus());
    }
}
