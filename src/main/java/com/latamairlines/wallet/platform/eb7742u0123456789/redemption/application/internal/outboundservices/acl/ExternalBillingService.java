package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.internal.outboundservices.acl;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.acl.BillingContextFacade;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * ACL service used by the `Redemption` bounded context to interact with Billing capabilities.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class ExternalBillingService {
    private final BillingContextFacade billingContextFacade;

    /**
     * Creates the service with the Billing ACL facade dependency.
     *
     * @param billingContextFacade billing bounded-context facade
     */
    public ExternalBillingService(BillingContextFacade billingContextFacade) {
        this.billingContextFacade = billingContextFacade;
    }

    /**
     * Checks whether a voucher exists.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher exists, false otherwise
     */
    public boolean existsVoucher(VoucherId voucherId) {
        return billingContextFacade.existsVoucherById(voucherId.voucherId());
    }

    /**
     * Checks whether a voucher is eligible for redemption.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher is eligible for redemption, false otherwise
     */
    public boolean isVoucherEligibleForRedemption(VoucherId voucherId) {
        return billingContextFacade.isVoucherEligibleForRedemption(voucherId.voucherId());
    }

    /**
     * Fetches the balance of a voucher.
     *
     * @param voucherId voucher identifier
     * @return optional voucher balance, empty when the voucher is not found
     */
    public Optional<Money> fetchVoucherBalance(VoucherId voucherId) {
        var currency = billingContextFacade.fetchVoucherBalanceCurrency(voucherId.voucherId());
        if (currency.isEmpty()) return Optional.empty();
        var amount = billingContextFacade.fetchVoucherBalanceAmount(voucherId.voucherId());
        return Optional.of(new Money(amount, currency));
    }
}
