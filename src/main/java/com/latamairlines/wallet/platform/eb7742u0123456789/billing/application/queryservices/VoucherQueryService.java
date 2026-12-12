package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.queryservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetAllVouchersQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetVoucherByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Application service contract for `voucher` read queries.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface VoucherQueryService {
    /**
     * Handles retrieval of all vouchers.
     *
     * @param query all-vouchers query
     * @return the vouchers currently stored
     * @see GetAllVouchersQuery
     */
    List<Voucher> handle(GetAllVouchersQuery query);

    /**
     * Handles retrieval of a voucher by id.
     *
     * @param query voucher-id query
     * @return matching voucher, if found
     * @see GetVoucherByIdQuery
     */
    Optional<Voucher> handle(GetVoucherByIdQuery query);
}
