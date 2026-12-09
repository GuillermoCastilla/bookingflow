package com.bookingflow.application.service;

import com.bookingflow.domain.exception.BookingOverlapException;
import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.port.in.CreateBookingCommand;
import com.bookingflow.domain.port.in.CreateBookingUseCase;
import com.bookingflow.domain.port.out.BookingRepositoryPort;

public class CreateBookingService implements CreateBookingUseCase {

    private final BookingRepositoryPort bookingRepositoryPort;

    public CreateBookingService(BookingRepositoryPort bookingRepositoryPort) {
        this.bookingRepositoryPort = bookingRepositoryPort;
    }
    @Override
    public Booking execute(CreateBookingCommand command) {
        bookingRepositoryPort.findConfirmedByBusiness(command.businessId()).forEach(booking -> {
            if (booking.getTimeSlot().overlapsWith(command.timeSlot())) {
                throw new BookingOverlapException("Booking overlap");
            }
        });
        return bookingRepositoryPort.save(Booking.create(command.businessId(), command.serviceId(), command.customerId(), command.timeSlot()));
    }
}
