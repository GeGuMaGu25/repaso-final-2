package com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.assemblers;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.entities.VoucherPersistenceEntity;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;

/**
 * Static assembler between voucher domain and persistence representations.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public final class VoucherPersistenceAssembler {

    private VoucherPersistenceAssembler() {
    }

    public static Voucher toDomainFromPersistence(VoucherPersistenceEntity entity) {
        if (entity == null) return null;
        return Voucher.reconstitute(
                entity.getId(),
                entity.getVoucherCode(),
                entity.getPassengerDocument(),
                toDomainFromPersistence(entity.getBalance()),
                entity.getActiveRedemptionId());
    }

    /**
     * Copies the voucher domain state into a persistence entity.
     * For an existing voucher, the entity must be the one loaded from the database,
     * so its version is kept and optimistic locking is applied when it is saved.
     *
     * @param voucher The voucher aggregate.
     * @param entity The persistence entity to update.
     * @return The updated persistence entity.
     */
    public static VoucherPersistenceEntity toPersistenceFromDomain(Voucher voucher, VoucherPersistenceEntity entity) {
        if (voucher == null) return null;
        entity.setVoucherCode(voucher.getVoucherCode());
        entity.setPassengerDocument(voucher.getPassengerDocument());
        entity.setBalance(toPersistenceFromDomain(voucher.getBalance()));
        entity.setActiveRedemptionId(voucher.getActiveRedemptionId());
        return entity;
    }

    private static Money toDomainFromPersistence(MoneyPersistenceEmbeddable value) {
        return value == null ? null : new Money(value.getAmount(), value.getCurrency());
    }

    private static MoneyPersistenceEmbeddable toPersistenceFromDomain(Money value) {
        return value == null ? null : new MoneyPersistenceEmbeddable(value.amount(), value.currency());
    }
}
