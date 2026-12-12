package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * VoucherCode Value Object.
 *
 * <p>
 * This value object represents the unique code of a travel voucher.
 * It throws an IllegalArgumentException if the code is null or does not follow
 * the format LTM-XXXXXX, where X represents a numeric digit.
 * </p>
 *
 * @param code The voucher code, such as LTM-100001.
 * @author Gustavo Alonso Olivares Lao
 */
public record VoucherCode(String code) {
    private static final Pattern CODE_PATTERN = Pattern.compile("^LTM-\\d{6}$");

    /**
     * Compact constructor for VoucherCode.
     * Validates that the code is not null and follows the format LTM-XXXXXX.
     * @throws IllegalArgumentException if the code is null or has an invalid format.
     */
    public VoucherCode {
        if (code == null || !CODE_PATTERN.matcher(code).matches()) {
            throw new IllegalArgumentException("Voucher code must follow the format LTM-XXXXXX, where X is a numeric digit");
        }
    }
}
