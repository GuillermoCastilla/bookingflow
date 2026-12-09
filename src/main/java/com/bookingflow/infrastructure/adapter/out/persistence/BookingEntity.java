package com.bookingflow.infrastructure.adapter.out.persistence;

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
    private UUID serviceId;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    protected BookingEntity() {
    }

    public BookingEntity(UUID id, UUID businessId, UUID serviceId, UUID customerId,
                         LocalDateTime startTime, LocalDateTime endTime, BookingStatus status) {
        this.id = id;
        this.businessId = businessId;
        this.serviceId = serviceId;
        this.customerId = customerId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public UUID getBusinessId() {
        return businessId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public BookingStatus getStatus() {
        return status;
    }
}
