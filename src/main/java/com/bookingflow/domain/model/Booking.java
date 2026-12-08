package com.bookingflow.domain.model;

import com.bookingflow.domain.exception.BookingCancellationException;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Booking {
    private final UUID id;
    private final UUID businessId;
    private final UUID serviceId;
    private final UUID customerId;
    private final TimeSlot timeSlot;
    private BookingStatus status;

    public Booking(UUID id, UUID businessId, UUID serviceId, UUID customerId, TimeSlot timeSlot, BookingStatus status) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
        this.businessId = Objects.requireNonNull(businessId, "businessId cannot be null");
        this.serviceId = Objects.requireNonNull(serviceId, "serviceId cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "customerId cannot be null");
        this.timeSlot = Objects.requireNonNull(timeSlot, "timeSlot cannot be null");
        this.status = Objects.requireNonNull(status, "status cannot be null");
    }

    public static Booking create(UUID businessId, UUID serviceId, UUID customerId, TimeSlot timeSlot) {
        return new Booking(UUID.randomUUID(), businessId, serviceId, customerId, timeSlot, BookingStatus.CONFIRMED);
    }

    public void cancel(LocalDateTime currentTime, int minHoursBeforeCancellation) {
        Objects.requireNonNull(currentTime, "currentTime cannot be null");
        if (this.status == BookingStatus.CANCELLED) {
            throw new BookingCancellationException("Booking already cancelled");
        }
        if (currentTime.isAfter(this.timeSlot.start().minusHours(minHoursBeforeCancellation))) {
            throw new BookingCancellationException(String.format("Minimum hours before cancellation exceeded: %d", minHoursBeforeCancellation));
        }
        this.status = BookingStatus.CANCELLED;
    }

    public UUID getId() {
        return id;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public UUID getBusinessId() {
        return businessId;
    }
}
