package com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.acl;

import java.math.BigDecimal;

/**
 * ACL facade that exposes Billing bounded context capabilities to other contexts.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface BillingContextFacade {
    /**
     * Checks whether a voucher exists.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher exists, false otherwise
     */
    boolean existsVoucherById(Long voucherId);

    /**
     * Checks whether a voucher is eligible for redemption.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher exists and is eligible for redemption, false otherwise
     */
    boolean isVoucherEligibleForRedemption(Long voucherId);

    /**
     * Fetches the balance amount of a voucher.
     *
     * @param voucherId voucher identifier
     * @return balance amount, or {@code BigDecimal.ZERO} when the voucher is not found
     */
    BigDecimal fetchVoucherBalanceAmount(Long voucherId);

    /**
     * Fetches the balance currency of a voucher.
     *
     * @param voucherId voucher identifier
     * @return balance ISO-4217 currency code, or an empty string when the voucher is not found
     */
    String fetchVoucherBalanceCurrency(Long voucherId);
}
