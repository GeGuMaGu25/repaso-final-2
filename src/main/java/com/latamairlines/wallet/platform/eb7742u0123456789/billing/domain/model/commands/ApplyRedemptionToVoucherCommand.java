package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands;

import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;

/**
 * Command to apply a redemption to a voucher
 * @param voucherId the id of the voucher.
 *                  Cannot be null
 * @param redemptionId the id of the redemption to apply.
 *                     Cannot be null
 * @param redeemedAmount the amount to subtract from the voucher balance.
 *                       Cannot be null
 * @author Gustavo Alonso Olivares Lao
 */
public record ApplyRedemptionToVoucherCommand(Long voucherId, Long redemptionId, Money redeemedAmount) {

    /**
     * Constructor
     * @throws IllegalArgumentException if voucherId, redemptionId or redeemedAmount is null
     */
    public ApplyRedemptionToVoucherCommand {
        if (voucherId == null) {
            throw new IllegalArgumentException("voucherId cannot be null");
        }
        if (redemptionId == null) {
            throw new IllegalArgumentException("redemptionId cannot be null");
        }
        if (redeemedAmount == null) {
            throw new IllegalArgumentException("redeemedAmount cannot be null");
        }
    }
}
