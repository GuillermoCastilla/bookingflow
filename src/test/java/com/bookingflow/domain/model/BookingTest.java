package com.bookingflow.domain.model;

import com.bookingflow.domain.exception.BookingCancellationException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BookingTest {

    @Test
    void shouldStartAsConfirmed() {
        TimeSlot slot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 18, 0),
                LocalDateTime.of(2026, 12, 10, 18, 30)
        );
        Booking booking = Booking.create(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), slot);

        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
    }

    @Test
    void shouldCancelBooking() {
        TimeSlot slot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 18, 0),
                LocalDateTime.of(2026, 12, 10, 19, 0)
        );
        Booking booking = Booking.create(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), slot);
        LocalDateTime now = LocalDateTime.of(2026, 12, 10, 16, 0);

        booking.cancel(now, 1);

        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
    }

    @Test
    void shouldThrowWhenAlreadyCancelled() {
        TimeSlot slot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 18, 0),
                LocalDateTime.of(2026, 12, 10, 19, 0)
        );
        Booking booking = Booking.create(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), slot);
        LocalDateTime now = LocalDateTime.of(2026, 12, 10, 16, 0);
        booking.cancel(now, 1);

        assertThrows(BookingCancellationException.class, () -> booking.cancel(now, 1));
    }

    @Test
    void shouldThrowWhenTooCloseToStartTime() {
        TimeSlot slot = new TimeSlot(
                LocalDateTime.of(2026, 12, 10, 18, 0),
                LocalDateTime.of(2026, 12, 10, 19, 30)
        );
        Booking booking = Booking.create(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), slot);
        LocalDateTime now = LocalDateTime.of(2026, 12, 10, 17, 0);

        assertThrows(BookingCancellationException.class, () -> booking.cancel(now, 2));
    }
}
