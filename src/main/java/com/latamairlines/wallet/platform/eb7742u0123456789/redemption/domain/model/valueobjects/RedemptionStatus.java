package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects;

/**
 * Enumeration representing the redemption status.
 *
 * <p>
 * This enumeration is used to track the lifecycle of a redemption.
 * </p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
public enum RedemptionStatus {
    /**
     * The redemption has been registered and is waiting to be processed. It is the initial status.
     */
    PENDING,
    /**
     * The redemption has been confirmed.
     */
    CONFIRMED,
    /**
     * The redemption has been cancelled.
     */
    CANCELLED,
    /**
     * The redemption has been rejected.
     */
    REJECTED
}
