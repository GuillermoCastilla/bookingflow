package com.bookingflow.application.service;

import com.bookingflow.domain.exception.BookingOverlapException;
import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.model.BookingStatus;
import com.bookingflow.domain.model.TimeSlot;
import com.bookingflow.domain.port.in.CreateBookingCommand;
import com.bookingflow.domain.port.out.BookingRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CreateBookingServiceTest {

    private BookingRepositoryPort repository;
    private CreateBookingService service;

    @BeforeEach
    public void setup() {
        repository = new InMemoryBookingRepository();
        service = new CreateBookingService(repository);
    }

    @Test
    void shouldCreateAndSaveBookingIfSlotIsFree() {
        UUID businessId = UUID.randomUUID();
        TimeSlot timeSlot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 10, 30)
        );
        CreateBookingCommand command = new CreateBookingCommand(
                businessId, UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );

        Booking created = service.execute(command);

        assertNotNull(created.getId());
        assertEquals(BookingStatus.CONFIRMED, created.getStatus());
        assertEquals(1, repository.findConfirmedByBusiness(businessId).size());
    }

    @Test
    void shouldThrowExceptionIfSlotIsNotFree() {
        UUID businessId = UUID.randomUUID();
        TimeSlot timeSlot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 10, 20),
                LocalDateTime.of(2026, 12, 10, 10, 55)
        );
        CreateBookingCommand command = new CreateBookingCommand(
                businessId, UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );

        service.execute(command);

        assertThrows(BookingOverlapException.class, () -> service.execute(command));
        assertEquals(1, repository.findConfirmedByBusiness(businessId).size());
    }

    @Test
    void shouldAllowBookingForOtherBusinessInSameSlot() {
        TimeSlot timeSlot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 10, 20),
                LocalDateTime.of(2026, 12, 10, 10, 55)
        );
        CreateBookingCommand command1 = new CreateBookingCommand(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );
        CreateBookingCommand command2 = new CreateBookingCommand(
                UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), timeSlot
        );

        service.execute(command1);

        assertDoesNotThrow(() -> service.execute(command2));
    }

    static class InMemoryBookingRepository implements BookingRepositoryPort {

        private final List<Booking> bookings = new ArrayList<>();

        @Override
        public Booking save(Booking booking) {
            bookings.add(booking);
            return booking;
        }

        @Override
        public List<Booking> findConfirmedByBusiness(UUID businessId) {
            return bookings.stream()
                    .filter(booking -> booking.getBusinessId().equals(businessId)
                            && booking.getStatus() == BookingStatus.CONFIRMED)
                    .toList();
        }
    }
}
