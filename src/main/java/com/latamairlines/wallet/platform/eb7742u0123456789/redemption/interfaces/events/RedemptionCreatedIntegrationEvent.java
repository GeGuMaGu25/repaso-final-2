package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.events;

import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;

import java.time.LocalDateTime;

/**
 * Integration event published by the {@code redemption} bounded context when a new
 * redemption has been successfully created and persisted.
 *
 * <p>This is the <em>published language</em> of the {@code redemption} context.
 * Other bounded contexts (e.g. {@code billing}) must listen to this event rather
 * than to the internal domain event
 * {@link com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.events.RedemptionCreatedEvent}.</p>
 *
 * @param voucherId      The identity of the redeemed voucher.
 * @param redemptionId   The identity assigned to the newly created redemption.
 * @param redeemedAmount The amount requested from the voucher balance.
 * @param requestedAt    The date and time of the request.
 * @author Gustavo Alonso Olivares Lao
 */
public record RedemptionCreatedIntegrationEvent(
        Long voucherId,
        Long redemptionId,
        Money redeemedAmount,
        LocalDateTime requestedAt) {
}
