package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects;

/**
 * Enumeration representing the operational status of a voucher.
 *
 * <p>
 * This status is not persisted: it is calculated as a domain invariant of the voucher aggregate.
 * </p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
public enum VoucherStatus {
    /**
     * The voucher has a balance greater than zero and no active redemption.
     */
    AVAILABLE,
    /**
     * The voucher has no balance or has an active redemption.
     */
    UNAVAILABLE
}
