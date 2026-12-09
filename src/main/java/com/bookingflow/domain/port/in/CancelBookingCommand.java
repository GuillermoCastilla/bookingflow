package com.bookingflow.domain.port.in;

import java.time.LocalDateTime;
import java.util.UUID;

public record CancelBookingCommand(UUID bookingId, LocalDateTime now, int minHoursBeforeCancellation) {

}
