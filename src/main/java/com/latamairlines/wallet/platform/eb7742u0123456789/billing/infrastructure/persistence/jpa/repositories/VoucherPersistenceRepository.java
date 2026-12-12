package com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.repositories;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.infrastructure.persistence.jpa.entities.VoucherPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for voucher persistence entities.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Repository
public interface VoucherPersistenceRepository extends JpaRepository<VoucherPersistenceEntity, Long> {
    boolean existsByActiveRedemptionId(Long activeRedemptionId);
}
