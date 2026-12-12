package com.latamairlines.wallet.platform.u202216448.billing.application.commandservices;

import com.latamairlines.wallet.platform.u202216448.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.u202216448.billing.domain.model.commands.SeedVouchersCommand;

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
}
