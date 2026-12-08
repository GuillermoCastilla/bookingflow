package com.bookingflow.domain.model;

import com.bookingflow.domain.exception.InvalidTimeSlotException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class TimeSlotTest {

    @Test
    void shouldCalculateDurationInMinutes(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 30);

        TimeSlot slot = new TimeSlot(start, end);

        assertEquals(30,slot.durationMinutes());
    }

    @Test
    void shouldThrowExceptionWhenEndIsNull(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);

        assertThrows(InvalidTimeSlotException.class, () -> new TimeSlot(start, null));
    }

    @Test
    void shouldThrowExceptionWhenStartIsNull(){
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 0);

        assertThrows(InvalidTimeSlotException.class, () -> new TimeSlot(null, end));
    }

    @Test
    void shouldThrowExceptionWhenEndIsEqualOrBeforeStart(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 11, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 0);

        assertThrows(InvalidTimeSlotException.class, () -> new TimeSlot(start,end));
    }

    @Test
    void shouldNotOverlapWhenIsSeparateTimeSlots(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 30);

        TimeSlot slot = new TimeSlot(start, end);

        start = LocalDateTime.of(2026, 12, 10, 11, 0);
        end = LocalDateTime.of(2026, 12, 10, 11, 30);

        TimeSlot slot2 = new TimeSlot(start, end);

        assertFalse(slot.overlapsWith(slot2));
    }

    @Test
    void shouldNotOverlapWhenTimeSlotsAreGlued(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 30);

        TimeSlot slot = new TimeSlot(start, end);

        start = LocalDateTime.of(2026, 12, 10, 10, 30);
        end = LocalDateTime.of(2026, 12, 10, 11, 30);

        TimeSlot slot2 = new TimeSlot(start, end);

        assertFalse(slot.overlapsWith(slot2));
    }

    @Test
    void shouldOverlapWhenOneTimeSlotIsPartiallyInsideOther(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 30);

        TimeSlot slot = new TimeSlot(start, end);

        start = LocalDateTime.of(2026, 12, 10, 10, 15);
        end = LocalDateTime.of(2026, 12, 10, 11, 30);

        TimeSlot slot2 = new TimeSlot(start, end);

        assertTrue(slot.overlapsWith(slot2));
    }

    @Test
    void shouldOverlapWhenOneTimeSlotIsInsideOther(){
        LocalDateTime start = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 10, 10, 30);

        TimeSlot slot = new TimeSlot(start, end);

        start = LocalDateTime.of(2026, 12, 10, 10, 10);
        end = LocalDateTime.of(2026, 12, 10, 10, 20);

        TimeSlot slot2 = new TimeSlot(start, end);

        assertTrue(slot.overlapsWith(slot2));
    }
}
