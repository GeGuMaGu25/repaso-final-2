package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Redemption resource.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Schema(
    name = "RedemptionResponse",
    description = "Redemption information response",
    example = "{\"id\": 1, \"voucherId\": 1, \"flightNumber\": \"LA2450\", \"redeemedAmount\": 150.00, \"redeemedCurrency\": \"USD\", \"redemptionStatus\": \"PENDING\", \"requestedAt\": \"2026-12-12 10:30:00\"}"
)
public record RedemptionResource(
    @Schema(description = "Redemption unique identifier", example = "1")
    Long id,

    @Schema(description = "Identifier of the redeemed voucher", example = "1")
    Long voucherId,

    @Schema(description = "Flight number", example = "LA2450")
    String flightNumber,

    @Schema(description = "Amount requested from the voucher balance", example = "150.00")
    BigDecimal redeemedAmount,

    @Schema(description = "ISO-4217 currency code of the redeemed amount", example = "USD")
    String redeemedCurrency,

    @Schema(description = "Redemption status", example = "PENDING", allowableValues = {"PENDING", "CONFIRMED", "CANCELLED", "REJECTED"})
    String redemptionStatus,

    @Schema(description = "Date and time of the request (yyyy-MM-dd HH:mm:ss)", example = "2026-12-12 10:30:00")
    String requestedAt
) {
}
