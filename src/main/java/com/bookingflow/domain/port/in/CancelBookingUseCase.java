package com.bookingflow.domain.port.in;

import com.bookingflow.domain.model.Booking;

public interface CancelBookingUseCase {
    void execute(CancelBookingCommand command);
}
