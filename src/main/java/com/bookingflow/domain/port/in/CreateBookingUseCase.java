package com.bookingflow.domain.port.in;

import com.bookingflow.domain.model.Booking;

public interface CreateBookingUseCase {
    Booking execute(CreateBookingCommand command);
}
