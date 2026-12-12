package com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.repositories;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;

import java.util.List;
import java.util.Optional;

/**
 * Voucher repository port.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface VoucherRepository {
    Optional<Voucher> findById(Long id);

    List<Voucher> findAll();

    Voucher save(Voucher voucher);

    boolean isEmpty();

    boolean existsByActiveRedemptionId(Long activeRedemptionId);
}
