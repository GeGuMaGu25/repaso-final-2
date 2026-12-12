package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.internal.eventhandlers;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.events.RedemptionCreatedEvent;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.events.RedemptionCreatedIntegrationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Internal application-layer handler for the {@link RedemptionCreatedEvent} domain event.
 *
 * <p>Translates the internal domain event into a {@link RedemptionCreatedIntegrationEvent}
 * and re-publishes it on the Spring event bus. This is the only place where a domain
 * event crosses the boundary between the domain layer and the published language of the
 * {@code redemption} bounded context.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service("redemptionRedemptionCreatedEventHandler")
public class RedemptionCreatedEventHandler {

    private final ApplicationEventPublisher eventPublisher;

    /**
     * Constructor.
     *
     * @param eventPublisher Spring application event publisher
     */
    public RedemptionCreatedEventHandler(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Receives the internal {@link RedemptionCreatedEvent} and publishes the
     * corresponding {@link RedemptionCreatedIntegrationEvent} for cross-context consumers.
     *
     * @param event the internal domain event
     */
    @EventListener
    public void on(RedemptionCreatedEvent event) {
        eventPublisher.publishEvent(new RedemptionCreatedIntegrationEvent(
                event.voucherId(),
                event.redemptionId(),
                event.redeemedAmount(),
                event.requestedAt()));
    }
}
