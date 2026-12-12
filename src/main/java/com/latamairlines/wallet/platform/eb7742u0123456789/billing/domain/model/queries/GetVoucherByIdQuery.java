package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries;

/**
 * Query to get voucher by id.
 *
 * @param voucherId The ID of the voucher to retrieve. Cannot be null or less than or equal to 0.
 * @author Gustavo Alonso Olivares Lao
 */
public record GetVoucherByIdQuery(Long voucherId) {
    /**
     * Compact constructor for GetVoucherByIdQuery.
     * Validates that the voucher id is not null and is greater than 0.
     * @throws IllegalArgumentException if the voucher id is null or less than or equal to 0.
     */
    public GetVoucherByIdQuery {
        if (voucherId == null || voucherId <= 0) throw new IllegalArgumentException("Voucher id is required.");
    }
}
