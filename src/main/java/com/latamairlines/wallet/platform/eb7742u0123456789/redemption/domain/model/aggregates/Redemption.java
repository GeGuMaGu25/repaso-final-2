package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.commands.CreateRedemptionCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.events.RedemptionCreatedEvent;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.FlightNumber;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.RedemptionStatus;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.valueobjects.VoucherId;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.domain.model.valueobjects.Money;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Redemption aggregate root.
 *
 * <p>
 * Represents the redemption of a travel voucher to pay for a flight.
 * A new redemption starts with the PENDING status.
 * </p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Getter
public class Redemption extends AbstractDomainAggregateRoot<Redemption> {
    /**
     * The unique identifier for the redemption.
     */
    private Long id;

    /**
     * The identifier of the redeemed voucher managed in the billing bounded context.
     */
    private VoucherId voucherId;

    /**
     * The number of the flight paid with the redemption.
     */
    private FlightNumber flightNumber;

    /**
     * The amount requested from the voucher balance.
     */
    private Money redeemedAmount;

    /**
     * The current status of the redemption.
     */
    private RedemptionStatus redemptionStatus;

    /**
     * The date and time of the request.
     */
    private LocalDateTime requestedAt;

    /**
     * Constructor for Redemption.
     * Initializes a new redemption with the PENDING status.
     * @param voucherId The voucher id.
     * @param flightNumber The flight number.
     * @param redeemedAmount The redeemed amount.
     * @param requestedAt The date and time of the request.
     */
    public Redemption(VoucherId voucherId, FlightNumber flightNumber, Money redeemedAmount, LocalDateTime requestedAt) {
        this.voucherId = Objects.requireNonNull(voucherId, "voucherId is required");
        this.flightNumber = Objects.requireNonNull(flightNumber, "flightNumber is required");
        this.redeemedAmount = Objects.requireNonNull(redeemedAmount, "redeemedAmount is required");
        this.requestedAt = Objects.requireNonNull(requestedAt, "requestedAt is required");
        this.redemptionStatus = RedemptionStatus.PENDING;
    }

    /**
     * Constructor for Redemption with a CreateRedemptionCommand.
     * @param command The CreateRedemptionCommand.
     */
    public Redemption(CreateRedemptionCommand command) {
        this(
                command.voucherId(),
                command.flightNumber(),
                command.redeemedAmount(),
                command.requestedAt());
    }

    /**
     * Reconstitutes an existing redemption from persistence state.
     *
     * @param id The unique identifier.
     * @param voucherId The voucher id.
     * @param flightNumber The flight number.
     * @param redeemedAmount The redeemed amount.
     * @param redemptionStatus The redemption status.
     * @param requestedAt The date and time of the request.
     * @return The reconstituted Redemption instance.
     */
    public static Redemption reconstitute(
            Long id,
            VoucherId voucherId,
            FlightNumber flightNumber,
            Money redeemedAmount,
            RedemptionStatus redemptionStatus,
            LocalDateTime requestedAt) {
        var redemption = new Redemption(voucherId, flightNumber, redeemedAmount, requestedAt);
        redemption.id = id;
        redemption.redemptionStatus = redemptionStatus;
        return redemption;
    }

    /**
     * Signals that this redemption has just been created and persisted.
     *
     * <p>Called by the repository adapter after the JPA identity has been assigned.
     * Registers a {@link RedemptionCreatedEvent} so the infrastructure can publish it
     * to interested subscribers.</p>
     */
    public void onCreated() {
        registerDomainEvent(RedemptionCreatedEvent.from(this));
    }

    /**
     * Gets the redemption status name.
     * @return The redemption status name.
     */
    public String getRedemptionStatusName() {
        return this.redemptionStatus.name();
    }
}
