package com.latamairlines.wallet.platform.u202216448.redemption.infrastructure.persistence.jpa.repositories;

import com.latamairlines.wallet.platform.u202216448.redemption.infrastructure.persistence.jpa.entities.RedemptionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for redemption persistence entities.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Repository
public interface RedemptionPersistenceRepository extends JpaRepository<RedemptionPersistenceEntity, Long> {
}
