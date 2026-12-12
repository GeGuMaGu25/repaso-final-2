package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.commands;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.FlightNumber;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;

import java.time.LocalDateTime;

/**
 * Command to create a redemption
 * @param voucherId the id of the voucher to redeem.
 *                  Cannot be null
 * @param flightNumber the flight number.
 *                     Cannot be null
 * @param redeemedAmount the amount requested from the voucher balance.
 *                       Cannot be null, its amount must be greater than 0.00
 * @param requestedAt the date and time of the request.
 *                    Cannot be null or after the current date and time
 * @author Gustavo Alonso Olivares Lao
 */
public record CreateRedemptionCommand(
        VoucherId voucherId,
        FlightNumber flightNumber,
        Money redeemedAmount,
        LocalDateTime requestedAt) {

    /**
     * Constructor
     * @throws IllegalArgumentException if voucherId, flightNumber, redeemedAmount or requestedAt is null
     * @throws IllegalArgumentException if the redeemed amount is not greater than 0.00
     * @throws IllegalArgumentException if requestedAt is after the current date and time
     */
    public CreateRedemptionCommand {
        if (voucherId == null) {
            throw new IllegalArgumentException("voucherId cannot be null");
        }
        if (flightNumber == null) {
            throw new IllegalArgumentException("flightNumber cannot be null");
        }
        if (redeemedAmount == null) {
            throw new IllegalArgumentException("redeemedAmount cannot be null");
        }
        if (!redeemedAmount.isGreaterThanZero()) {
            throw new IllegalArgumentException("redeemedAmount must be greater than 0.00");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("requestedAt cannot be null");
        }
        if (requestedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("requestedAt cannot be after the current date and time");
        }
    }
}
