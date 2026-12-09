package com.bookingflow.application.service;

import com.bookingflow.domain.exception.BookingCancellationException;
import com.bookingflow.domain.exception.BookingNotFoundException;
import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.port.in.CancelBookingCommand;
import com.bookingflow.domain.port.in.CancelBookingUseCase;
import com.bookingflow.domain.port.out.BookingRepositoryPort;

public class CancelBookingService implements CancelBookingUseCase {

    private final BookingRepositoryPort repository;

    public CancelBookingService(BookingRepositoryPort bookingRepositoryPort) {
        this.repository = bookingRepositoryPort;
    }

    @Override
    public void execute(CancelBookingCommand command) {
        Booking booking = repository.findById(command.bookingId())
                .orElseThrow(() -> new BookingNotFoundException("booking id not found"));
        booking.cancel(command.now(), command.minHoursBeforeCancellation());
        repository.save(booking);
    }
}
