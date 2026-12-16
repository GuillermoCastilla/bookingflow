package com.bookingflow.infrastructure.config;

import com.bookingflow.application.service.CancelBookingService;
import com.bookingflow.application.service.CreateBookingService;
import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.port.in.CancelBookingCommand;
import com.bookingflow.domain.port.in.CancelBookingUseCase;
import com.bookingflow.domain.port.in.CreateBookingCommand;
import com.bookingflow.domain.port.in.CreateBookingUseCase;
import com.bookingflow.domain.port.out.BookingRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateBookingUseCase createBookingUseCase(BookingRepositoryPort bookingRepositoryPort) {
        return new CreateBookingService(bookingRepositoryPort);
    }

    @Bean
    public CancelBookingUseCase cancelBookingUseCase(BookingRepositoryPort bookingRepositoryPort) {
        return new CancelBookingService(bookingRepositoryPort);
    }
}
