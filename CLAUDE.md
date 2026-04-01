# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
./gradlew build          # Build and run all tests
./gradlew bootRun        # Run the application (requires MONGODB_CONNECTION_STRING env var)
./gradlew test           # Run all tests
./gradlew test --tests "com.example.spring_boot_crash_course.SomeTest"  # Run a single test class
./gradlew clean build    # Clean rebuild
```

## Environment

- **Port:** 8085
- **Required env var:** `MONGODB_CONNECTION_STRING` — MongoDB connection URI

## Tech Stack

- **Language:** Kotlin (JVM 21)
- **Framework:** Spring Boot with Spring Web, Spring Security
- **Database:** MongoDB via Spring Data MongoDB (both sync and reactive drivers) + Kotlin Coroutine Driver
- **Async:** Reactor + Kotlin Coroutines
- **Auth:** JWT via JJWT 0.12.6

## Architecture

Standard Spring Boot layered architecture:

- **Controllers** — REST endpoints (`@RestController`)
- **Services** — Business logic
- **Repositories** — MongoDB data access (`@Repository`, extending `MongoRepository` or reactive equivalents)
- **Models/Entities** — MongoDB documents (`@Document`)

Security is handled via Spring Security with JWT tokens. The reactive MongoDB driver supports coroutine-based async
operations.

## Package Structure

All code lives under `com.example.spring_boot_crash_course`.

## Testing

Tests use `@SpringBootTest` (full context) with JUnit 5. Spring Security test support is included for testing secured
endpoints.
