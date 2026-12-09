package com.bookingflow.infrastructure.adapter.out.persistance;

import com.bookingflow.domain.model.BookingStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "bookings")
public class BookingEntity {
    @Id
    private UUID id;
    @Column(name = "business_id", nullable = false)
    private UUID businessId;
    @Column(name = "service_id", nullable = false)
    private UUID service_id;
    @Column(name = "customer_id", nullable = false)
    private UUID customer_id;
    @Column(name = "start_time", nullable = false)
    private LocalDateTime start_time;
    @Column(name = "end_time", nullable = false)
    private LocalDateTime end_time;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    public BookingEntity(UUID id, UUID businessId, UUID service_id, UUID customer_id, LocalDateTime start_time, LocalDateTime end_time, BookingStatus status) {
        this.id = id;
        this.businessId = businessId;
        this.service_id = service_id;
        this.customer_id = customer_id;
        this.start_time = start_time;
        this.end_time = end_time;
        this.status = status;
    }

    protected BookingEntity() {}

    public UUID getId() {
        return id;
    }

    public UUID getBusinessId() {
        return businessId;
    }

    public UUID getService_id() {
        return service_id;
    }

    public UUID getCustomer_id() {
        return customer_id;
    }

    public LocalDateTime getStart_time() {
        return start_time;
    }

    public LocalDateTime getEnd_time() {
        return end_time;
    }

    public BookingStatus getStatus() {
        return status;
    }
}
