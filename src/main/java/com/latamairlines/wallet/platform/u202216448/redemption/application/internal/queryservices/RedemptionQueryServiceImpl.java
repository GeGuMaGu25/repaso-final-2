package com.latamairlines.wallet.platform.u202216448.redemption.application.internal.queryservices;

import com.latamairlines.wallet.platform.u202216448.redemption.application.queryservices.RedemptionQueryService;
import com.latamairlines.wallet.platform.u202216448.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.u202216448.redemption.domain.model.queries.GetRedemptionByIdQuery;
import com.latamairlines.wallet.platform.u202216448.redemption.domain.repositories.RedemptionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves redemption read queries.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class RedemptionQueryServiceImpl implements RedemptionQueryService {
    private final RedemptionRepository redemptionRepository;

    public RedemptionQueryServiceImpl(RedemptionRepository redemptionRepository) {
        this.redemptionRepository = redemptionRepository;
    }

    @Override
    public Optional<Redemption> handle(GetRedemptionByIdQuery query) {
        return redemptionRepository.findById(query.id());
    }
}
