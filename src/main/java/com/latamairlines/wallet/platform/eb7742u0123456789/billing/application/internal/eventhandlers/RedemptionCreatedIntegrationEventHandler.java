package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.internal.eventhandlers;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.commandservices.VoucherCommandService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.commands.ApplyRedemptionToVoucherCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.events.RedemptionCreatedIntegrationEvent;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application-layer event handler for {@link RedemptionCreatedIntegrationEvent}.
 *
 * <p>When a new redemption is registered in the {@code redemption} bounded context,
 * this handler subtracts the redeemed amount from the voucher balance and assigns the
 * redemption id as the active redemption of the voucher, so the voucher becomes UNAVAILABLE.</p>
 *
 * <p>Integrity is guaranteed because the handler:</p>
 * <ul>
 *     <li>is idempotent: a redemption id that was already processed is ignored;</li>
 *     <li>runs within a single transaction, so the voucher update is atomic;</li>
 *     <li>relies on optimistic locking ({@code @Version}) in the voucher persistence entity
 *     to prevent inconsistencies under concurrent accesses.</li>
 * </ul>
 *
 * <p>Note: this handler references {@code redemption.interfaces.events} — the
 * published language of the {@code redemption} context — never an internal
 * domain type from {@code redemption.domain}.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service("billingRedemptionCreatedIntegrationEventHandler")
@Slf4j
public class RedemptionCreatedIntegrationEventHandler {
    private final VoucherCommandService voucherCommandService;

    /**
     * Constructor.
     *
     * @param voucherCommandService the voucher command service
     * @see VoucherCommandService
     */
    public RedemptionCreatedIntegrationEventHandler(VoucherCommandService voucherCommandService) {
        this.voucherCommandService = voucherCommandService;
    }

    /**
     * Handles the {@link RedemptionCreatedIntegrationEvent}.
     *
     * <p>Delegates to {@link VoucherCommandService#handle(ApplyRedemptionToVoucherCommand)}
     * within a single transaction.</p>
     *
     * @param event the {@link RedemptionCreatedIntegrationEvent} published by the {@code redemption} context
     */
    @EventListener
    @Transactional
    public void on(RedemptionCreatedIntegrationEvent event) {
        var command = new ApplyRedemptionToVoucherCommand(event.voucherId(), event.redemptionId(), event.redeemedAmount());
        var result = voucherCommandService.handle(command);

        if (result instanceof Result.Failure(var error)) {
            log.warn("Failed to apply redemption {} to voucher {}: {}", event.redemptionId(), event.voucherId(), error.message());
        }
    }
}
