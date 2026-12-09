package com.bookingflow.infrastructure.adapter.out.persistence;

import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.model.TimeSlot;

public class BookingPersistenceMapper {

    public static BookingEntity toEntity(Booking booking) {
        return new BookingEntity(
                booking.getId(),
                booking.getBusinessId(),
                booking.getServiceId(),
                booking.getCustomerId(),
                booking.getTimeSlot().start(),
                booking.getTimeSlot().end(),
                booking.getStatus()
        );
    }

    public static Booking toDomain(BookingEntity entity) {
        return new Booking(
                entity.getId(),
                entity.getBusinessId(),
                entity.getServiceId(),
                entity.getCustomerId(),
                new TimeSlot(entity.getStartTime(), entity.getEndTime()),
                entity.getStatus()
        );
    }
}
