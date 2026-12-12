package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects.VoucherCode;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects.VoucherStatus;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import lombok.Getter;

import java.util.Objects;

/**
 * Voucher aggregate root.
 *
 * <p>
 * Represents a corporate travel credit voucher issued to a passenger in the LATAM Corporate Wallet.
 * The voucher status is not persisted: it is calculated as a domain invariant.
 * A voucher is AVAILABLE when its balance is greater than 0.00 and it has no active redemption,
 * and UNAVAILABLE otherwise.
 * </p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Getter
public class Voucher extends AbstractDomainAggregateRoot<Voucher> {
    /**
     * The unique identifier for the voucher.
     */
    private Long id;

    /**
     * The unique code of the voucher.
     */
    private VoucherCode voucherCode;

    /**
     * The document of the passenger who owns the voucher.
     */
    private String passengerDocument;

    /**
     * The available balance of the voucher.
     */
    private Money balance;

    /**
     * The identifier of the redemption currently applied to the voucher, used for operational concurrency control.
     * It is null when the voucher has no active redemption.
     */
    private Long activeRedemptionId;

    /**
     * Constructor for Voucher.
     * @param voucherCode The voucher code.
     * @param passengerDocument The passenger document. Cannot be null or blank.
     * @param balance The balance.
     * @throws IllegalArgumentException if the passenger document is null or blank.
     */
    public Voucher(VoucherCode voucherCode, String passengerDocument, Money balance) {
        if (passengerDocument == null || passengerDocument.isBlank()) {
            throw new IllegalArgumentException("Passenger document cannot be null or blank");
        }
        this.voucherCode = Objects.requireNonNull(voucherCode, "voucherCode is required");
        this.passengerDocument = passengerDocument;
        this.balance = Objects.requireNonNull(balance, "balance is required");
        this.activeRedemptionId = null;
    }

    /**
     * Reconstitutes an existing voucher from persistence state.
     *
     * @param id The unique identifier.
     * @param voucherCode The voucher code.
     * @param passengerDocument The passenger document.
     * @param balance The balance.
     * @param activeRedemptionId The active redemption id. It can be null.
     * @return The reconstituted Voucher instance.
     */
    public static Voucher reconstitute(
            Long id,
            VoucherCode voucherCode,
            String passengerDocument,
            Money balance,
            Long activeRedemptionId) {
        var voucher = new Voucher(voucherCode, passengerDocument, balance);
        voucher.id = id;
        voucher.activeRedemptionId = activeRedemptionId;
        return voucher;
    }

    /**
     * Calculates the operational status of the voucher.
     * @return AVAILABLE if the balance is greater than 0.00 and there is no active redemption, UNAVAILABLE otherwise.
     */
    public VoucherStatus getVoucherStatus() {
        return balance.isGreaterThanZero() && activeRedemptionId == null
                ? VoucherStatus.AVAILABLE
                : VoucherStatus.UNAVAILABLE;
    }

    /**
     * Checks whether the voucher can be redeemed.
     * @return true if the voucher status is AVAILABLE, false otherwise.
     */
    public boolean isEligibleForRedemption() {
        return getVoucherStatus() == VoucherStatus.AVAILABLE;
    }

    /**
     * Applies a redemption to the voucher.
     *
     * <p>Subtracts the redeemed amount from the balance with the immutable {@link Money#subtract(Money)} method
     * and assigns the redemption id as the active redemption. While the voucher has an active redemption,
     * it is not eligible for redemption and its status is UNAVAILABLE.</p>
     *
     * @param redemptionId The id of the redemption to apply. Cannot be null.
     * @param redeemedAmount The redeemed amount. It must have the same currency as the balance and cannot exceed it.
     * @throws IllegalArgumentException if the redemption id is null, the currency does not match or the amount exceeds the balance.
     */
    public void applyRedemption(Long redemptionId, Money redeemedAmount) {
        if (redemptionId == null) {
            throw new IllegalArgumentException("Redemption id cannot be null");
        }
        this.balance = this.balance.subtract(redeemedAmount);
        this.activeRedemptionId = redemptionId;
    }

    /**
     * Gets the voucher status name.
     * @return The voucher status name.
     */
    public String getVoucherStatusName() {
        return getVoucherStatus().name();
    }
}
