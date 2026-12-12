package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects;

/**
 * VoucherId Value Object.
 *
 * <p>
 * This value object represents the identifier of a voucher managed in the billing bounded context.
 * It throws an IllegalArgumentException if the voucher id is null or less than 1.
 * </p>
 *
 * @param voucherId The voucher id. It must be greater than 0.
 * @author Gustavo Alonso Olivares Lao
 */
public record VoucherId(Long voucherId) {

    /**
     * Compact constructor for VoucherId.
     * Validates that the voucher id is not null and is greater than 0.
     * @throws IllegalArgumentException if the voucher id is null or less than 1.
     */
    public VoucherId {
        if (voucherId == null || voucherId < 1) {
            throw new IllegalArgumentException("Voucher id cannot be null or less than 1");
        }
    }
}
