# BookingFlow

A backend booking and scheduling engine built with **Java 21**, **Spring Boot 3.4**, and **Hexagonal Architecture (Ports & Adapters)**, designed to enforce strict domain invariants (such as preventing overlapping reservations and invalid cancellations) completely decoupled from framework and persistence details.

---

## Architecture

BookingFlow follows **Hexagonal Architecture** so that core business rules remain 100% framework-agnostic and unit-testable without starting a Spring context or database:

```text
src/main/java/com/bookingflow/
├── domain/                     # Pure Java — zero Spring/JPA dependencies
│   ├── model/                  # Entities & Value Objects (Booking, TimeSlot, BookingStatus)
│   ├── port/
│   │   ├── in/                 # Inbound use cases & commands (CreateBookingUseCase, CancelBookingUseCase)
│   │   └── out/                # Outbound repository contracts (BookingRepositoryPort)
│   └── exception/              # Domain exceptions (BookingOverlapException, InvalidTimeSlotException, ...)
├── application/
│   └── service/                # Use-case orchestration (CreateBookingService, CancelBookingService)
└── infrastructure/
    └── adapter/
        └── out/persistence/    # Spring Data JPA entity, mapper & repository adapter
```

---

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 3.4.1 (`spring-boot-starter-web`, `spring-boot-starter-validation`, `spring-boot-starter-data-jpa`)
- **Database:** PostgreSQL
- **Migrations:** Flyway (`src/main/resources/db/migration/V1__create_bookings_table.sql`)
- **Testing:** JUnit 5 & Mockito (`spring-boot-starter-test`)
- **Build Tool:** Apache Maven

---

## Key Features & Domain Rules

- **TimeSlot validation:** Enforces valid start/end boundaries at value-object level (`TimeSlot`).
- **Overlap prevention:** Blocks conflicting reservations for the same resource via `BookingOverlapException`.
- **Controlled lifecycle:** State transitions managed through `BookingStatus` and `CancelBookingService` with explicit domain exceptions (`BookingCancellationException`, `BookingNotFoundException`).
- **Schema versioning:** Reproducible PostgreSQL schema managed with Flyway migrations.
- **Fast unit test suite:** Domain models and application services tested in isolation (`BookingTest`, `TimeSlotTest`, `CreateBookingServiceTest`, `CancelBookingServiceTest`).

---

## Running Locally

### Prerequisites
- JDK 21+
- Maven 3.9+ (or use the included `./mvnw` wrapper)
- PostgreSQL 15+

### Run Tests
```bash
./mvnw test
```

### Run Application
Configure your PostgreSQL connection in `src/main/resources/application.properties` (or via environment variables) and run:
```bash
./mvnw spring-boot:run
```

---

## Roadmap

- [x] Core domain model (`Booking`, `TimeSlot`, `BookingStatus`) & unit tests
- [x] Application services (`CreateBookingService`, `CancelBookingService`) & unit tests
- [x] PostgreSQL persistence adapter (JPA + Mapper) & Flyway initial migration
- [ ] Spring bean wiring (`BeanConfiguration`) & REST inbound adapter (`BookingController`)
- [ ] Global exception handler (`@RestControllerAdvice`) & integration tests (Testcontainers)
- [ ] Docker Compose setup & OpenAPI/Swagger documentation
