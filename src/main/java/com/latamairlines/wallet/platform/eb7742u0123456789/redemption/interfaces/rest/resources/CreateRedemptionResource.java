package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Create redemption resource.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Schema(
    name = "CreateRedemptionRequest",
    description = "Request payload for registering a new redemption of a voucher",
    example = "{\"voucherId\": 1, \"flightNumber\": \"LA2450\", \"redeemedAmount\": 150.00, \"redeemedCurrency\": \"USD\", \"requestedAt\": \"2026-12-12 10:30:00\"}"
)
public record CreateRedemptionResource(
    @NotNull(message = "{validation.not-null}")
    @Schema(description = "Identifier of the voucher to redeem", example = "1")
    Long voucherId,

    @NotBlank(message = "{validation.not-blank}")
    @Schema(description = "Flight number: 2 uppercase letters followed by 3 or 4 digits", example = "LA2450")
    String flightNumber,

    @NotNull(message = "{validation.not-null}")
    @Schema(description = "Amount requested from the voucher balance. It must be greater than 0.00", example = "150.00")
    BigDecimal redeemedAmount,

    @NotBlank(message = "{validation.not-blank}")
    @Schema(description = "ISO-4217 currency code of the redeemed amount. It must match the voucher balance currency", example = "USD")
    String redeemedCurrency,

    @NotBlank(message = "{validation.not-blank}")
    @Schema(description = "Date and time of the request with the format yyyy-MM-dd HH:mm:ss. It cannot be after the current date and time", example = "2026-12-12 10:30:00")
    String requestedAt
) {
}
