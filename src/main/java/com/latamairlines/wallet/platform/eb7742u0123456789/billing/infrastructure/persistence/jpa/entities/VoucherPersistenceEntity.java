package com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.entities;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.valueobjects.VoucherCode;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.converters.VoucherCodePersistenceConverter;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for vouchers.
 *
 * <p>The voucher status is not persisted, since it is calculated by the voucher aggregate.
 * The {@code version} attribute applies optimistic locking to prevent inconsistencies
 * when the voucher is updated by concurrent accesses.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Entity
@Table(name = "vouchers")
@Getter
@Setter
@NoArgsConstructor
public class VoucherPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = VoucherCodePersistenceConverter.class)
    @Column(nullable = false, unique = true, length = 10)
    private VoucherCode voucherCode;

    @Column(nullable = false)
    private String passengerDocument;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "balance_amount", nullable = false, precision = 19, scale = 2)),
            @AttributeOverride(name = "currency", column = @Column(name = "balance_currency", nullable = false, length = 3))})
    private MoneyPersistenceEmbeddable balance;

    @Column
    private Long activeRedemptionId;

    @Version
    private Long version;
}
