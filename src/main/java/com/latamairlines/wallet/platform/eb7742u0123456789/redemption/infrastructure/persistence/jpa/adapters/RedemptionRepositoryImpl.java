package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.adapters;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.repositories.RedemptionRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.assemblers.RedemptionPersistenceAssembler;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.infrastructure.persistence.jpa.repositories.RedemptionPersistenceRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the redemption domain repository port with Spring Data JPA.
 *
 * <p>When a new redemption is saved, it registers and publishes the redemption created domain event.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Repository
public class RedemptionRepositoryImpl implements RedemptionRepository {

    private final RedemptionPersistenceRepository redemptionPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public RedemptionRepositoryImpl(
            RedemptionPersistenceRepository redemptionPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.redemptionPersistenceRepository = redemptionPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<Redemption> findById(Long id) {
        return redemptionPersistenceRepository.findById(id).map(RedemptionPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Redemption save(Redemption redemption) {
        boolean isNew = redemption.getId() == null;
        var savedEntity = redemptionPersistenceRepository.save(RedemptionPersistenceAssembler.toPersistenceFromDomain(redemption));
        var savedRedemption = RedemptionPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedRedemption.onCreated();
            domainEventPublisher.publishAndClearEvents(savedRedemption);
        }
        return savedRedemption;
    }
}
