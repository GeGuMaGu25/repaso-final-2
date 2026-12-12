package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.queryservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.queries.GetRedemptionByIdQuery;

import java.util.Optional;

/**
 * Application service contract for `redemption` read queries.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface RedemptionQueryService {
    /**
     * Handles retrieval of a redemption by id.
     *
     * @param query redemption-id query
     * @return matching redemption, if found
     * @see GetRedemptionByIdQuery
     */
    Optional<Redemption> handle(GetRedemptionByIdQuery query);
}
