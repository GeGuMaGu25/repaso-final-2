package com.latamairlines.wallet.platform.u202216448.redemption.domain.repositories;

import com.latamairlines.wallet.platform.u202216448.redemption.domain.model.aggregates.Redemption;

import java.util.Optional;

/**
 * Redemption repository port.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface RedemptionRepository {
    Optional<Redemption> findById(Long id);

    Redemption save(Redemption redemption);
}
