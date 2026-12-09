package com.bookingflow.infrastructure.adapter.out.persistance;

import com.bookingflow.domain.model.Booking;
import com.bookingflow.domain.model.BookingStatus;
import com.bookingflow.domain.port.out.BookingRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaBookingRepositoryAdapter implements BookingRepositoryPort {

    private final SpringDataBookingRepository repository;

    public JpaBookingRepositoryAdapter(SpringDataBookingRepository springDataBookingRepository) {
        this.repository = springDataBookingRepository;
    }

    @Override
    public Booking save(Booking booking) {
        BookingEntity saved = repository.save(
                BookingPersistenceMapper.toEntity(booking)
        );
        return BookingPersistenceMapper.toDomain(saved);
    }

    @Override
    public List<Booking> findConfirmedByBusiness(UUID businessId) {
        return repository.findByBusinessIdAndStatus(
                businessId, BookingStatus.CONFIRMED).
                stream().map(BookingPersistenceMapper::toDomain).toList();
    }

    @Override
    public Optional<Booking> findById(UUID id) {
        return repository.findById(id).map(BookingPersistenceMapper::toDomain);
    }
}
