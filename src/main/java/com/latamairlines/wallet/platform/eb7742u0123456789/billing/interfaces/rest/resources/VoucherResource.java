package com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Voucher resource.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Schema(
    name = "VoucherResponse",
    description = "Voucher information response, including the calculated voucher status",
    example = "{\"id\": 1, \"voucherCode\": \"LTM-100001\", \"passengerDocument\": \"45892310\", \"balanceAmount\": 450.00, \"balanceCurrency\": \"USD\", \"activeRedemptionId\": null, \"voucherStatus\": \"AVAILABLE\"}"
)
public record VoucherResource(
    @Schema(description = "Voucher unique identifier", example = "1")
    Long id,

    @Schema(description = "Unique voucher code with the format LTM-XXXXXX", example = "LTM-100001")
    String voucherCode,

    @Schema(description = "Document of the passenger who owns the voucher", example = "45892310")
    String passengerDocument,

    @Schema(description = "Available balance amount", example = "450.00")
    BigDecimal balanceAmount,

    @Schema(description = "Balance ISO-4217 currency code", example = "USD")
    String balanceCurrency,

    @Schema(description = "Identifier of the active redemption. Null when the voucher has no active redemption", example = "null", nullable = true)
    Long activeRedemptionId,

    @Schema(description = "Calculated voucher status", example = "AVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
    String voucherStatus
) {
}
