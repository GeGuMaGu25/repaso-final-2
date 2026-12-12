package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.acl;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.queryservices.VoucherQueryService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetVoucherByIdQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.interfaces.acl.BillingContextFacade;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Application-layer implementation of the Billing ACL facade.
 *
 * <p>Provides a simplified integration surface for other bounded contexts that need voucher
 * information without coupling to Billing internal models.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class BillingContextFacadeImpl implements BillingContextFacade {
    private final VoucherQueryService voucherQueryService;

    public BillingContextFacadeImpl(VoucherQueryService voucherQueryService) {
        this.voucherQueryService = voucherQueryService;
    }

    /**
     * Checks whether a voucher exists through the Billing query service.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher exists, false otherwise
     */
    public boolean existsVoucherById(Long voucherId) {
        return fetchVoucher(voucherId).isPresent();
    }

    /**
     * Checks whether a voucher is eligible for redemption through the Billing query service.
     *
     * @param voucherId voucher identifier
     * @return true if the voucher exists and is eligible for redemption, false otherwise
     */
    public boolean isVoucherEligibleForRedemption(Long voucherId) {
        return fetchVoucher(voucherId).map(Voucher::isEligibleForRedemption).orElse(false);
    }

    /**
     * Fetches the balance amount of a voucher through the Billing query service.
     *
     * @param voucherId voucher identifier
     * @return balance amount, or {@code BigDecimal.ZERO} when the voucher is not found
     */
    public BigDecimal fetchVoucherBalanceAmount(Long voucherId) {
        return fetchVoucher(voucherId).map(voucher -> voucher.getBalance().amount()).orElse(BigDecimal.ZERO);
    }

    /**
     * Fetches the balance currency of a voucher through the Billing query service.
     *
     * @param voucherId voucher identifier
     * @return balance ISO-4217 currency code, or an empty string when the voucher is not found
     */
    public String fetchVoucherBalanceCurrency(Long voucherId) {
        return fetchVoucher(voucherId).map(voucher -> voucher.getBalance().currency()).orElse("");
    }

    private Optional<Voucher> fetchVoucher(Long voucherId) {
        if (voucherId == null || voucherId <= 0) return Optional.empty();
        return voucherQueryService.handle(new GetVoucherByIdQuery(voucherId));
    }
}
