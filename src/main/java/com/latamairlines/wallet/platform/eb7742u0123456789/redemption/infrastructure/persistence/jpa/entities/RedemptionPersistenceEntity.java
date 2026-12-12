package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.entities;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.FlightNumber;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.RedemptionStatus;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.converters.FlightNumberPersistenceConverter;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.converters.VoucherIdPersistenceConverter;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for redemptions.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Entity
@Table(name = "redemptions")
@Getter
@Setter
@NoArgsConstructor
public class RedemptionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = VoucherIdPersistenceConverter.class)
    @Column(nullable = false)
    private VoucherId voucherId;

    @Convert(converter = FlightNumberPersistenceConverter.class)
    @Column(nullable = false, length = 6)
    private FlightNumber flightNumber;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "redeemed_amount", nullable = false, precision = 19, scale = 2)),
            @AttributeOverride(name = "currency", column = @Column(name = "redeemed_currency", nullable = false, length = 3))})
    private MoneyPersistenceEmbeddable redeemedAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RedemptionStatus redemptionStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
