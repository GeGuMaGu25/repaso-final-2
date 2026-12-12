# Changelog

All notable changes to the **LATAM Corporate Wallet Platform** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html) and [Conventional Commits](https://www.conventionalcommits.org/).

---

## [1.0.1] - 2026-12-12

### Changed
- Restored the base package to `com.latamairlines.wallet.platform.eb7742u0123456789`, the main class to `Eb7742u0123456789Application` and the Maven `artifactId` and `name` to `eb7742u0123456789`, as in the initial project.

## [1.0.0] - 2026-12-12

### Added
- **Project Setup**: Maven project with Spring Boot 4.2.0, Spring Data JPA, MySQL (`latam_wallet_os` schema), Lombok and SpringDoc OpenAPI, with JPA auditing, virtual threads and English and Spanish message bundles.
- **Shared Kernel**:
  - `Result` / `ApplicationError` functional error handling and `AbstractDomainAggregateRoot`.
  - `SnakeCaseWithPluralizedTablePhysicalNamingStrategy` and `AuditableAbstractPersistenceEntity` (`created_at`, `updated_at`).
  - `DomainEventPublisher`, i18n (English by default and Spanish) and OpenAPI configuration.
  - RFC 9457 `GlobalExceptionHandler` with localized messages, including malformed request handling.
  - `Money` value object with immutable `subtract(Money)` and its persistence embeddable.
- **Billing Bounded Context**:
  - `Voucher` aggregate root with `VoucherCode` and calculated `VoucherStatus`.
  - Voucher seeding on `ApplicationReadyEvent` when the `vouchers` table is empty.
  - JPA persistence (`vouchers` table) with optimistic locking (`@Version`).
  - `GET /api/v1/vouchers` endpoint with OpenAPI documentation.
  - `BillingContextFacade` ACL for voucher eligibility and balance.
  - Idempotent and transactional `RedemptionCreatedIntegrationEvent` handler that subtracts the redeemed amount and sets the active redemption.
- **Redemption Bounded Context**:
  - `Redemption` aggregate root with `VoucherId`, `FlightNumber` and `RedemptionStatus` value objects.
  - `CreateRedemptionCommand` and command and query services that validate the voucher through `ExternalBillingService`.
  - `RedemptionCreatedEvent` domain event and `RedemptionCreatedIntegrationEvent` integration event.
  - JPA persistence (`redemptions` table) with converters, embeddables, assembler and repository adapter.
  - `POST /api/v1/redemptions` endpoint with OpenAPI documentation.
- **Documentation**: `README.md`, `CONTRIBUTING.md` and `CHANGELOG.md`.
