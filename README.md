# LATAM Corporate Wallet Platform

## Summary

LATAM Corporate Wallet Platform is a RESTful API that supports the Corporate Wallet of [LATAM Airlines](https://www.latamairlines.com/). It manages the issuance and redemption of corporate travel vouchers, so that companies can pay for their employees' flights with the balance of their vouchers.

## Description

The API is built on Domain-Driven Design (DDD) as a modular monolith with a layered architecture (`domain`, `application`, `infrastructure`, `interfaces`) and the CQRS pattern. Bounded contexts communicate through an Anti-Corruption Layer (ACL) and integration events.

### Bounded Contexts

| Bounded context | Responsibility |
|---|---|
| `billing` | Travel vouchers and their balance (`Voucher` aggregate root). Seeds the initial vouchers and applies redemptions to the voucher balance. |
| `redemption` | Voucher redemptions to pay for flights (`Redemption` aggregate root). Validates redemptions against `billing` through the ACL and publishes `RedemptionCreatedIntegrationEvent`. |
| `shared` | Shared kernel: base aggregate root, auditable persistence entity, `Result` / `ApplicationError`, RFC 9457 error handling, i18n, OpenAPI, snake case pluralized naming strategy and the `Money` value object. |

### Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/v1/vouchers` | Returns all vouchers, including the calculated `voucherStatus`. |
| `POST` | `/api/v1/redemptions` | Registers a redemption. Returns `201 Created` with the created resource, including its generated `id` and `redemptionStatus`. |

Request body example for `POST /api/v1/redemptions`:

```json
{
  "voucherId": 1,
  "flightNumber": "LA2450",
  "redeemedAmount": 150.00,
  "redeemedCurrency": "USD",
  "requestedAt": "2026-12-12 10:30:00"
}
```

Error responses follow RFC 9457 (`ProblemDetail`) and are localized in English (default) or Spanish according to the `Accept-Language` header:

- `400 Bad Request`: invalid input data.
- `404 Not Found`: the voucher does not exist.
- `422 Unprocessable Entity`: the voucher is not eligible for redemption, the currency does not match the voucher balance currency or the amount exceeds the voucher balance.

### Business Rules

- `Money` (shared kernel) holds `amount` (greater than or equal to `0.00`) and `currency` (ISO-4217 code of 3 uppercase letters). `subtract(Money)` returns a new `Money` and never modifies the original one.
- `voucherCode` is unique and follows the format `LTM-XXXXXX`, where `X` is a digit.
- `voucherStatus` is not persisted: it is `AVAILABLE` when the balance is greater than `0.00` and there is no active redemption, otherwise `UNAVAILABLE`.
- A voucher with an `activeRedemptionId` is not eligible for redemption.
- `flightNumber` has 2 uppercase letters followed by 3 or 4 digits (e.g. `LA2450`).
- `redeemedAmount` must be greater than `0.00`, use the voucher balance currency and not exceed the voucher balance.
- `requestedAt` uses the format `yyyy-MM-dd HH:mm:ss` and cannot be after the current date and time.
- A new redemption starts as `PENDING` (`PENDING`, `CONFIRMED`, `CANCELLED`, `REJECTED`).
- When a redemption is created, `billing` handles `RedemptionCreatedIntegrationEvent` in a single idempotent transaction with optimistic locking (`@Version`): it subtracts the redeemed amount from the voucher balance and sets the `activeRedemptionId`.
- Vouchers and redemptions are auditable (`created_at`, `updated_at`).

### Seed Data

When the application is ready and the `vouchers` table is empty, the following vouchers are created:

| Id | Voucher code | Passenger document | Balance |
|---|---|---|---|
| 1 | `LTM-100001` | `45892310` | 450.00 USD |
| 2 | `LTM-100002` | `71204988` | 1200.50 USD |
| 3 | `LTM-100003` | `09481722` | 0.00 PEN |
| 4 | `LTM-100004` | `41029384` | 850.00 PEN |

## Technologies

- Java 27
- Spring Boot 4.2.0 (Spring Web, Spring Data JPA, Bean Validation)
- MySQL (schema `latam_wallet_os`)
- Lombok
- SpringDoc OpenAPI (Swagger UI)
- Maven

## Running the Application

1. Start a MySQL server. The `latam_wallet_os` schema is created automatically.
2. Set the database credentials (defaults: `root` / `password`, host `localhost`, port `3306`):

   ```bash
   export DATABASE_USER=root
   export DATABASE_PASSWORD=your-password
   ```

3. Run the application:

   ```bash
   mvn spring-boot:run
   ```

4. Open the API documentation at `http://localhost:8080/swagger-ui/index.html`.

## Author

- **Name:** Gustavo Alonso Olivares Lao
- **Student code:** u202216448
