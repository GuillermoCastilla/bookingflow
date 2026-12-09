package com.bookingflow.domain.port.in;

import com.bookingflow.domain.model.TimeSlot;
import com.bookingflow.domain.port.out.BookingRepositoryPort;

import java.util.UUID;

public record CreateBookingCommand(UUID businessId, UUID serviceId, UUID customerId, TimeSlot timeSlot)  {
}
