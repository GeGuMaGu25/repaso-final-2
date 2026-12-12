package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.repositories;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;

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
