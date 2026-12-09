package com.bookingflow.application.service;

import com.bookingflow.domain.exception.BookingCancellationException;
import com.bookingflow.domain.exception.BookingNotFoundException;
import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.model.BookingStatus;
import com.bookingflow.domain.model.TimeSlot;
import com.bookingflow.domain.port.in.CancelBookingCommand;
import com.bookingflow.domain.port.in.CreateBookingCommand;
import com.bookingflow.domain.port.out.BookingRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CancelBookingServiceTest {

    private InMemoryBookingRepository repository;
    private CreateBookingService createBookingService;
    private CancelBookingService cancelBookingService;

    @BeforeEach
    void setUp() {
        repository = new InMemoryBookingRepository();
        createBookingService = new CreateBookingService(repository);
        cancelBookingService = new CancelBookingService(repository);
    }

    @Test
    void shoudCancelAnExistingBooking() {
        UUID businessId = UUID.randomUUID();
        TimeSlot timeSlot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 10, 20),
                LocalDateTime.of(2026, 12, 10, 10, 55)
        );
        CreateBookingCommand command = new CreateBookingCommand(
                businessId, UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );
        UUID bookingId = createBookingService.execute(command).getId();

        CancelBookingCommand  command2 = new CancelBookingCommand(bookingId, LocalDateTime.now(), 1);
        cancelBookingService.execute(command2);

        assertEquals(BookingStatus.CANCELLED, repository.findById(bookingId).get().getStatus());
    }

    @Test
    void shouldThrowExceptionWhenBookingIdIsNotExisting(){
        CancelBookingCommand command = new CancelBookingCommand(UUID.randomUUID(), LocalDateTime.now(), 1);

        assertThrows(BookingNotFoundException.class,  () -> cancelBookingService.execute(command));
    }

    @Test
    void shouldThrowExceptionWhenCancellationIsToCloseToTimeSlot(){
        UUID businessId = UUID.randomUUID();
        TimeSlot timeSlot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 10, 20),
                LocalDateTime.of(2026, 12, 10, 10, 55)
        );
        CreateBookingCommand command = new CreateBookingCommand(
                businessId, UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );
        UUID bookingId = createBookingService.execute(command).getId();

        CancelBookingCommand  command2 = new CancelBookingCommand(bookingId, LocalDateTime.now(), 1000);

        assertThrows(BookingCancellationException.class,   () -> cancelBookingService.execute(command2));
    }

    static class InMemoryBookingRepository implements BookingRepositoryPort {
        private final Map<UUID, Booking> bookings = new HashMap<>();

        @Override
        public Booking save(Booking booking) {
            bookings.put(booking.getId(), booking);
            return booking;
        }

        @Override
        public List<Booking> findConfirmedByBusiness(UUID businessId) {
            return bookings.values().stream().filter(
                    booking -> booking.getBusinessId().equals(businessId)
                            && booking.getStatus() == BookingStatus.CONFIRMED)
                    .toList();
        }

        @Override
        public Optional<Booking> findById(UUID id) {
            return Optional.ofNullable(bookings.get(id));
        }
    }
}
