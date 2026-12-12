package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.commandservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.ApplyRedemptionToVoucherCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.SeedVouchersCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.ApplicationError;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link Voucher} aggregate.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface VoucherCommandService {
    /**
     * Handles the seeding of the initial vouchers.
     * The vouchers are only seeded when the voucher repository is empty.
     *
     * @param command seed vouchers command
     * @see SeedVouchersCommand
     */
    void handle(SeedVouchersCommand command);

    /**
     * Handles the application of a redemption to a voucher.
     * It is idempotent: if the redemption was already applied to a voucher, the voucher is not modified again.
     *
     * @param command command containing the voucher, the redemption and the redeemed amount
     * @return updated voucher identifier or an application error
     * @see ApplyRedemptionToVoucherCommand
     */
    Result<Long, ApplicationError> handle(ApplyRedemptionToVoucherCommand command);
}
