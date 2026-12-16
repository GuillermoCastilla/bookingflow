package com.bookingflow.infrastructure.adapter.in.web;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateBookingRequest(
        @NotNull UUID businessId,
        @NotNull UUID serviceId,
        @NotNull UUID customerId,
        @NotNull LocalDateTime start,
        @NotNull LocalDateTime end
    ) {
}
