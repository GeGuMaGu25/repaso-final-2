package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.events;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;

import java.time.LocalDateTime;

/**
 * Domain event published when a new {@link Redemption} is successfully created and persisted.
 *
 * <p>It is an internal concern of the {@code redemption} domain. It is translated into the
 * {@code RedemptionCreatedIntegrationEvent} before it crosses the bounded context boundary.</p>
 *
 * @param voucherId      The identity of the redeemed voucher.
 * @param redemptionId   The identity assigned to the newly created redemption.
 * @param redeemedAmount The amount requested from the voucher balance.
 * @param requestedAt    The date and time of the request.
 * @author Gustavo Alonso Olivares Lao
 */
public record RedemptionCreatedEvent(
        Long voucherId,
        Long redemptionId,
        Money redeemedAmount,
        LocalDateTime requestedAt) {

    /**
     * Convenience factory that extracts all needed fields from a saved {@link Redemption}.
     *
     * @param redemption the saved redemption (must already carry a non-null id)
     * @return a fully populated {@link RedemptionCreatedEvent}
     */
    public static RedemptionCreatedEvent from(Redemption redemption) {
        return new RedemptionCreatedEvent(
                redemption.getVoucherId().voucherId(),
                redemption.getId(),
                redemption.getRedeemedAmount(),
                redemption.getRequestedAt());
    }
}
