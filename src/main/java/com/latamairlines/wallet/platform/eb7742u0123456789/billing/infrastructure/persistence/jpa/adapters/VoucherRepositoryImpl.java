package com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.adapters;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.repositories.VoucherRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.assemblers.VoucherPersistenceAssembler;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.entities.VoucherPersistenceEntity;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.repositories.VoucherPersistenceRepository;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the voucher domain repository port with Spring Data JPA.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Repository
public class VoucherRepositoryImpl implements VoucherRepository {

    private final VoucherPersistenceRepository voucherPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public VoucherRepositoryImpl(
            VoucherPersistenceRepository voucherPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.voucherPersistenceRepository = voucherPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<Voucher> findById(Long id) {
        return voucherPersistenceRepository.findById(id).map(VoucherPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Voucher> findAll() {
        return voucherPersistenceRepository.findAll().stream()
                .map(VoucherPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public Voucher save(Voucher voucher) {
        // For an existing voucher, update the loaded entity so its version is checked (optimistic locking).
        // For a new voucher, use a new entity so JPA generates its id.
        var entity = voucher.getId() == null
                ? new VoucherPersistenceEntity()
                : voucherPersistenceRepository.findById(voucher.getId()).orElseGet(VoucherPersistenceEntity::new);
        var saved = voucherPersistenceRepository.save(VoucherPersistenceAssembler.toPersistenceFromDomain(voucher, entity));
        var savedVoucher = VoucherPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(voucher);
        return savedVoucher;
    }

    @Override
    public boolean isEmpty() {
        return voucherPersistenceRepository.count() == 0;
    }

    @Override
    public boolean existsByActiveRedemptionId(Long activeRedemptionId) {
        return voucherPersistenceRepository.existsByActiveRedemptionId(activeRedemptionId);
    }
}
