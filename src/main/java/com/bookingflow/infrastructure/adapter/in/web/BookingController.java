package com.bookingflow.infrastructure.adapter.in.web;

import com.bookingflow.domain.model.TimeSlot;
import com.bookingflow.domain.port.in.CancelBookingUseCase;
import com.bookingflow.domain.port.in.CreateBookingCommand;
import com.bookingflow.domain.port.in.CreateBookingUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final CreateBookingUseCase createBookingUseCase;
    private final CancelBookingUseCase cancelBookingUseCase;

    public BookingController(CreateBookingUseCase createBookingUseCase, CancelBookingUseCase cancelBookingUseCase) {
        this.createBookingUseCase = createBookingUseCase;
        this.cancelBookingUseCase = cancelBookingUseCase;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(
            @Valid @RequestBody CreateBookingRequest request
    ) {
        TimeSlot slot = new TimeSlot(request.start(), request.end());
        CreateBookingCommand command = new CreateBookingCommand(request.businessId(), request.serviceId(), request.customerId(), slot);
        createBookingUseCase.execute(command);
    }

}
