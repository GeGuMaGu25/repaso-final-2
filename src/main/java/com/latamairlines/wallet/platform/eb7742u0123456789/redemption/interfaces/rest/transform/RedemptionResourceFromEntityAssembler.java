package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.transform;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.interfaces.rest.resources.RedemptionResource;

/**
 * Assembler to convert a Redemption entity to a RedemptionResource.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public class RedemptionResourceFromEntityAssembler {
    /**
     * Converts a Redemption entity to a RedemptionResource.
     *
     * @param entity The {@link Redemption} entity to convert.
     * @return The {@link RedemptionResource} resource that results from the conversion.
     */
    public static RedemptionResource toResourceFromEntity(Redemption entity) {
        return new RedemptionResource(
                entity.getId(),
                entity.getVoucherId().voucherId(),
                entity.getFlightNumber().flightNumber(),
                entity.getRedeemedAmount().amount(),
                entity.getRedeemedAmount().currency(),
                entity.getRedemptionStatusName(),
                entity.getRequestedAt().format(CreateRedemptionCommandFromResourceAssembler.REQUESTED_AT_FORMATTER));
    }
}
