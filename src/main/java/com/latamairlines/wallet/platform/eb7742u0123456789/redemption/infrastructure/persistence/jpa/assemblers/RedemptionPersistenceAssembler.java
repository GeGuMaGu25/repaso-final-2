package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.assemblers;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.entities.RedemptionPersistenceEntity;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;

/**
 * Static assembler between redemption domain and persistence representations.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public final class RedemptionPersistenceAssembler {

    private RedemptionPersistenceAssembler() {
    }

    public static Redemption toDomainFromPersistence(RedemptionPersistenceEntity entity) {
        if (entity == null) return null;
        return Redemption.reconstitute(
                entity.getId(),
                entity.getVoucherId(),
                entity.getFlightNumber(),
                toDomainFromPersistence(entity.getRedeemedAmount()),
                entity.getRedemptionStatus(),
                entity.getRequestedAt());
    }

    public static RedemptionPersistenceEntity toPersistenceFromDomain(Redemption redemption) {
        if (redemption == null) return null;

        var entity = new RedemptionPersistenceEntity();
        // Only set ID if the redemption is being updated (has a non-null ID)
        // For new redemptions, leave ID null to allow JPA to generate it
        if (redemption.getId() != null) {
            entity.setId(redemption.getId());
        }
        entity.setVoucherId(redemption.getVoucherId());
        entity.setFlightNumber(redemption.getFlightNumber());
        entity.setRedeemedAmount(toPersistenceFromDomain(redemption.getRedeemedAmount()));
        entity.setRedemptionStatus(redemption.getRedemptionStatus());
        entity.setRequestedAt(redemption.getRequestedAt());
        return entity;
    }

    private static Money toDomainFromPersistence(MoneyPersistenceEmbeddable value) {
        return value == null ? null : new Money(value.getAmount(), value.getCurrency());
    }

    private static MoneyPersistenceEmbeddable toPersistenceFromDomain(Money value) {
        return value == null ? null : new MoneyPersistenceEmbeddable(value.amount(), value.currency());
    }
}
