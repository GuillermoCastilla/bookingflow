package com.bookingflow.domain.model;

import com.bookingflow.domain.exception.InvalidTimeSlotException;

import java.time.Duration;
import java.time.LocalDateTime;

public record TimeSlot(LocalDateTime start, LocalDateTime end) {
    public TimeSlot {
        if (start == null) {
            throw new InvalidTimeSlotException("Invalid TimeSlot constructor: start is null");
        }
        if (end == null) {
            throw new InvalidTimeSlotException("Invalid TimeSlot constructor: end is null");
        }
        if (!end.isAfter(start)) {
            throw new InvalidTimeSlotException("Invalid TimeSlot constructor: end must be after start");
        }
    }

    public long durationMinutes() {
        return Duration.between(start, end).toMinutes();
    }

    public boolean overlapsWith(TimeSlot other) {
        if (other == null) {
            throw new IllegalArgumentException("other cannot be null");
        }
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
    }
}
