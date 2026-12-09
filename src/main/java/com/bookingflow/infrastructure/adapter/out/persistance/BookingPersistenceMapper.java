package com.bookingflow.infrastructure.adapter.out.persistance;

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

    public static Booking toDomain(BookingEntity booking) {
        return new Booking(
                booking.getId(),
                booking.getBusinessId(),
                booking.getService_id(),
                booking.getCustomer_id(),
                new TimeSlot(
                        booking.getStart_time(),
                        booking.getEnd_time()
                ),
                booking.getStatus());
    }
}
