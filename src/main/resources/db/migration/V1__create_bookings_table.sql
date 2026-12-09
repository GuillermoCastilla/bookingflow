CREATE TABLE bookings (
    id UUID PRIMARY KEY,
    business_id UUID NOT NULL,
    service_id UUID NOT NULL,
    customer_id UUID NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE INDEX idx_bookings_business_status ON bookings (business_id, status);